package io.github.andrey_953.electrical.packet;

import io.github.andrey_953.electrical.element.Element;
import io.github.andrey_953.electrical.element.ElementInfo;

import java.util.List;

public interface ElementsPacket {
    public String getName();
    public List<ElementInfo<? extends Element>> getElements();
}
