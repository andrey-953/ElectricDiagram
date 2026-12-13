package io.github.andrey_953.electrical.electrical.event;

@FunctionalInterface
public interface DiagramListener {
    public void handle(DiagramEvent event);
}
