package io.github.andrey_953.electrical.electrical.components;

import io.github.andrey_953.electrical.electrical.element.Element;
import io.github.andrey_953.electrical.electrical.element.Parameter;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Resistor extends Element {
    private double resistance;

    public Resistor(double resistance) {
        if (resistance <= 0) throw new IllegalArgumentException("R > 0");
        this.resistance = resistance;
    }

    @Override public double getAmpere(double u)           { return u / resistance; }
    @Override public double getDerivativeAmpere(double u) { return 1f / resistance; }

    @Override
    public List<Parameter> getParameters() {
        return List.of(
            new Parameter("Resistance", this::getResistance, this::setResistance)
        );
    }
}
