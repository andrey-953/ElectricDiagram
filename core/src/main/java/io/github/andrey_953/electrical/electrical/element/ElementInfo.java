package io.github.andrey_953.electrical.electrical.element;

import lombok.NonNull;

import java.util.function.Supplier;

public interface ElementInfo {
    @NonNull String getName();

    @NonNull Element create();

    ElementDrawable getDrawable();

    static ElementInfo info(String name, Supplier<Element> factory, ElementDrawable drawable){
        return new ElementInfo() {
            @Override
            public @NonNull String getName() {
                return name;
            }

            @Override
            public @NonNull Element create() {
                return factory.get();
            }

            @Override
            public ElementDrawable getDrawable() {
                return drawable;
            }
        };
    }

    static ElementInfo info(String name, Supplier<Element> factory){
        return new ElementInfo() {
            @Override
            public @NonNull String getName() {
                return name;
            }

            @Override
            public @NonNull Element create() {
                return factory.get();
            }

            @Override
            public ElementDrawable getDrawable() {
                return null;
            }
        };
    }
}
