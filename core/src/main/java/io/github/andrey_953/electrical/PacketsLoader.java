package io.github.andrey_953.electrical;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import io.github.andrey_953.electrical.mod.Mod;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public class PacketsLoader{
    public Mod load(FileHandle file) {
        Gdx.app.log("PacketsLoader", "Load mod: "+file.name());
        URL jarUrl;
        try {
            jarUrl = file.file().toURI().toURL();
        } catch (MalformedURLException e) {
            Gdx.app.error("PacketsLoader", "Fail load file: " + file);
            throw new RuntimeException("Fail load file: " + file, e);
        }
        ClassLoader parentLoader = Mod.class.getClassLoader();

        URLClassLoader loader = new URLClassLoader(new URL[]{jarUrl}, parentLoader);
        try {
            ServiceLoader<Mod> serviceLoader = ServiceLoader.load(Mod.class, loader);

            Mod mod = null;
            int count = 0;
            for (Mod candidate : serviceLoader) {
                count++;
                if (mod == null) {
                    mod = candidate;
                } else {
                    Gdx.app.log("PacketsLoader",
                        "Found multiple Mod implementations in " + file
                            + ", using only the first one");
                }
            }

            if (mod == null) {
                Gdx.app.error("PacketsLoader",
                    "No Mod implementation found in: " + file
                        + " (expected META-INF/services/"
                        + Mod.class.getName() + ")");
                loader.close();
                return null;
            }

            mod.init(Drop.context);

            return mod;

        } catch (IOException e) {
            try { loader.close(); } catch (IOException ignored) { }
            throw new RuntimeException("Fail to load mod from: " + file, e);

        } catch (ServiceConfigurationError e) {
            try { loader.close(); } catch (IOException ignored) { }
            Gdx.app.error("PacketsLoader",
                "Service configuration error in " + file + ": " + e.getMessage());
            return null;
        }
    }
}
