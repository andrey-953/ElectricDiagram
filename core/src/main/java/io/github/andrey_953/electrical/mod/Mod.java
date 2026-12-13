package io.github.andrey_953.electrical.mod;

import io.github.andrey_953.electrical.data.GlobalContext;
import io.github.andrey_953.electrical.diagram.DiagramContext;

public interface Mod {
    public void init(GlobalContext context);
    public void startDiagram(DiagramContext context);
}
