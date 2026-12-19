package io.github.andrey_953.electrical.diagram.service;

import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;

public interface Service {
    default String name(){return getClass().getSimpleName();}
    void init(DiagramContext context);
}
