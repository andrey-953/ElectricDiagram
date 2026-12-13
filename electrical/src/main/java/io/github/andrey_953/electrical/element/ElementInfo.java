package io.github.andrey_953.electrical.element;

import lombok.NonNull;

public interface ElementInfo {
    @NonNull String getName();

    @NonNull Element create();

    ElementDrawable getDrawable();
}
