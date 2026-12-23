package io.github.andrey_953.electrical.electrical.element;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class Parameter {
    public final String label;
    public final Supplier<Double> getter;
    public final Consumer<Double> setter;

    private Parameter(String label, Supplier<Double> getter, Consumer<Double> setter) {
        this.label = label;
        this.getter = getter;
        this.setter = setter;
    }

    public static Parameter of(String label, Supplier<Double> getter, Consumer<Double> setter){
        return new Parameter(label, getter, setter);
    }
}
