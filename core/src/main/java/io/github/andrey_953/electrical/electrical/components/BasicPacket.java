package io.github.andrey_953.electrical.electrical.components;

import io.avaje.spi.ServiceProvider;
import io.github.andrey_953.electrical.electrical.element.ElementInfo;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;
import java.util.List;

@ServiceProvider(ElementsPacket.class)
public class BasicPacket implements ElementsPacket {
    private final List<ElementInfo> elements = List.of(
        ElementInfo.info("Resistor", Resistor::new, new Resistor.Drawable()),
        ElementInfo.info("VoltageSource", VoltageSource::new, new VoltageSource.Drawable()),
        ElementInfo.info("Diode", Diode::new, new Diode.Drawable())
    );

    @Override
    public String getName() {
        return "Basic";
    }

    @Override
    public List<ElementInfo> getElements() {
        return elements;
    }
}
