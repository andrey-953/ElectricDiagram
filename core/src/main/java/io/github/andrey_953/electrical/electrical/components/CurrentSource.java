package io.github.andrey_953.electrical.electrical.components;

import io.github.andrey_953.electrical.electrical.element.Element;

/** I = const, течёт от input к output. */
public class CurrentSource extends Element {
    private final double current;
    public CurrentSource(double current) { this.current = current; }

    @Override public double getAmpere(double u)           { return current; }
    @Override public double getDerivativeAmpere(double u) { return 0f; }
}
