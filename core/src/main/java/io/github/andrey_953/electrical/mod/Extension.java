package io.github.andrey_953.electrical.mod;

import io.github.andrey_953.electrical.data.GlobalContext;
import io.github.andrey_953.electrical.diagram.DiagramContext;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;

import java.util.List;

public interface Extension {
    public void init(GlobalContext context);
    public void startDiagram(DiagramContext context);
    default List<ElementsPacket> getPackets(){return List.of();}
    default String getName() { return getClass().getSimpleName();}
}
