package io.github.andrey_953.electrical.electrical.event;

import lombok.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DiagramEventSystem {
    private final List<DiagramListener> listeners = new ArrayList<>();

    public void addListener(@NonNull DiagramListener listener){
        Objects.requireNonNull(listener, "listener must not be null");

        listeners.add(listener);
    }


    public void fire(DiagramEvent event){
        for (DiagramListener listener: listeners){
            listener.handle(event);
        }
    }
}
