package io.github.andrey_953.electrical.loaders;

import com.badlogic.gdx.Gdx;
import io.github.andrey_953.electrical.Drop;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;
import io.github.andrey_953.electrical.diagram.service.Service;

import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public class InternalLoader {
    public static void load() {
        Gdx.app.log("InternalLoader", "Load internal services");
        ClassLoader loader = InternalLoader.class.getClassLoader();
        try {
            for (Service service : ServiceLoader.load(Service.class, loader)) {
                Drop.context.services.addService(service);
            }
            for (ElementsPacket packet : ServiceLoader.load(ElementsPacket.class, loader)) {
                Drop.context.packets.addPacket(packet);
            }
        } catch (ServiceConfigurationError e) {
            Gdx.app.error("InternalLoader","Service configuration error", e);
        }
    }
}
