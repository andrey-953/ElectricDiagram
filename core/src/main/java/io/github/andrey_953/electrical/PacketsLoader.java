package io.github.andrey_953.electrical;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import io.github.andrey_953.electrical.mod.Extension;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public class PacketsLoader{
    public Extension load(FileHandle file) {
        Gdx.app.log("PacketsLoader", "Load mod: "+file.name());
        URL jarUrl;
        try {
            jarUrl = file.file().toURI().toURL();
        } catch (MalformedURLException e) {
            Gdx.app.error("PacketsLoader", "Fail load file: " + file);
            throw new RuntimeException("Fail load file: " + file, e);
        }
        ClassLoader parentLoader = Extension.class.getClassLoader();

        URLClassLoader loader = new URLClassLoader(new URL[]{jarUrl}, parentLoader);
        try {
            ServiceLoader<Extension> serviceLoader = ServiceLoader.load(Extension.class, loader);

            Extension extension = null;
            int count = 0;
            for (Extension candidate : serviceLoader) {
                count++;
                if (extension == null) {
                    extension = candidate;
                } else {
                    Gdx.app.log("PacketsLoader",
                        "Found multiple Mod implementations in " + file
                            + ", using only the first one");
                }
            }

            if (extension == null) {
                Gdx.app.error("PacketsLoader",
                    "No Mod implementation found in: " + file
                        + " (expected META-INF/services/"
                        + Extension.class.getName() + ")");
                loader.close();
                return null;
            }

            extension.init(Drop.context);

            return extension;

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
