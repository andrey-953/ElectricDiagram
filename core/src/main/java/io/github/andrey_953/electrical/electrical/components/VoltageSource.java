package io.github.andrey_953.electrical.electrical.components;

import io.github.andrey_953.electrical.electrical.element.Element;
import lombok.Getter;

/**
 * «Мягкий» источник ЭДС: I = g·(U − EMF). В равновесии V_input − V_output = EMF.
 * g большое — источник жёсткий, но конечное, чтобы не делить на бесконечность.
 */
@Getter
public class VoltageSource extends Element {
    private static final double G = 1e5f;
    private final double emf;

    public VoltageSource(double emf) { this.emf = emf; }

    @Override public double getAmpere(double u)           { return G * (u - emf); }
    @Override public double getDerivativeAmpere(double u) { return G; }
}
