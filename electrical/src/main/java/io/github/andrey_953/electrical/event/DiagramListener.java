package io.github.andrey_953.electrical.event;

@FunctionalInterface
public interface DiagramListener {
    public void handle(DiagramEvent event);
}
