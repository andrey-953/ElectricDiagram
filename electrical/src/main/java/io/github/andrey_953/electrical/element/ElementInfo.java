package io.github.andrey_953.electrical.element;

public interface ElementInfo<T extends Element> {
    String getName();
    T create();
    ElementDrawable getDrawable();
}
