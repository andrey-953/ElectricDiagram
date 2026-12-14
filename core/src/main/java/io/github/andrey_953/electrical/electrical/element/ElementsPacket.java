package io.github.andrey_953.electrical.electrical.element;

import java.util.List;

public interface ElementsPacket {
    default String getName(){return getClass().getSimpleName();}
    List<ElementInfo> getElements();
}
