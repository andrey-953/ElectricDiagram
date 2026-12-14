package io.github.andrey_953.electrical.loaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import io.github.andrey_953.electrical.Drop;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;
import io.github.andrey_953.electrical.diagram.service.Service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public class ExternalLoader {
    public static void load(FileHandle[] files) {
        StringBuilder builder = new StringBuilder("Loading ");
        builder.append(files.length);
        builder.append(" extensions");
        for (FileHandle handle: files){
            builder.append("\n - ");
            builder.append(handle.name());
        }
        Gdx.app.log("ExtensionLoader", builder.toString());

        URL[] urls = new URL[files.length];
        for (int i=0;i<files.length;++i){
            try {
                urls[i] = files[i].file().toURI().toURL();
            } catch (MalformedURLException e) {
                Gdx.app.error("ExtensionLoader", "Fail load file: " + files[i]);
                throw new RuntimeException("Fail load file: " + files[i], e);
            }
        }

        URLClassLoader loader = new URLClassLoader(urls, ExternalLoader.class.getClassLoader());
        try {
            for (Service service : ServiceLoader.load(Service.class, loader)) {
                if (service.getClass().getClassLoader() == loader) {
                    Drop.context.services.addService(service);
                }
            }
            for (ElementsPacket packet : ServiceLoader.load(ElementsPacket.class, loader)) {
                if (packet.getClass().getClassLoader() == loader) {
                    Drop.context.packets.addPacket(packet);
                }
            }
        } catch (ServiceConfigurationError e) {
            try { loader.close(); } catch (IOException ignored) { }
            Gdx.app.error("ExtensionLoader","Service configuration error", e);
        }
    }
}
