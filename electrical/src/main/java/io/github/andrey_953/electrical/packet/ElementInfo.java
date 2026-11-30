package io.github.andrey_953.electrical.packet;

import io.github.andrey_953.electrical.Element;
import io.github.andrey_953.electrical.ElementDrawable;

public interface ElementInfo {
    String getName();
    Element create();
    ElementDrawable getDrawable();
}
