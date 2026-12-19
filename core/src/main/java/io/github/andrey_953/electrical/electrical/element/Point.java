package io.github.andrey_953.electrical.electrical.element;

import com.badlogic.gdx.math.MathUtils;
import lombok.Getter;
import lombok.NonNull;

public class Point {
    private static final double MAX_DELTA = 10f;
    @Getter private double potential = 0;
    @Getter private boolean fixed = false;
    private double ampere = 0;
    private double derivativeAmpere = 0;
    private final Runnable update;

    public Point(@NonNull Runnable update) {
        this.update = update;
    }

    public void fixAt(float v) {
        this.fixed = true;
        this.potential = v;
        change();
    }
    public void unfixed(){
        fixed = false;
        change();
    }
    public void setPotential(double v) { if (!fixed) this.potential = v; }

    public void addAmpere(double ampere){
        this.ampere += ampere;
    }
    public void addDerivativeAmpere(double ampere){
        derivativeAmpere += ampere;
    }

    public void update(double eps){
        if (fixed) return;
        double delta = ampere/derivativeAmpere*eps;
        delta = MathUtils.clamp(delta, -MAX_DELTA, MAX_DELTA);
        potential -= delta;
        reset();
    }
    public void reset(){
        ampere = 0;
        derivativeAmpere = 0;
    }

    public void change() {
        update.run();
    }
}
