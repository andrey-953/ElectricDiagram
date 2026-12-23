package io.github.andrey_953.electrical.electrical.components;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import io.github.andrey_953.electrical.electrical.element.Element;
import io.github.andrey_953.electrical.electrical.element.ElementDrawable;
import io.github.andrey_953.electrical.electrical.element.Parameter;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Diode extends Element {
    private double saturationCurrent = 1e-12;
    private double thermalVoltage = 0.026;
    private static final double EXP_ARG_MAX = 40.0;

    private double expArg(double u) {
        return Math.min(u / thermalVoltage, EXP_ARG_MAX);
    }

    @Override
    public double getAmpere(double u) {
        return saturationCurrent * (Math.exp(expArg(u)) - 1.);
    }

    @Override
    public double getDerivativeAmpere(double u) {
        return saturationCurrent / thermalVoltage * Math.exp(expArg(u));
    }

    public void setThermalVoltage(double thermalVoltage) {
        if (thermalVoltage <= 0){
            throw new IllegalStateException("Voltage must be > 0");
        }
        this.thermalVoltage = thermalVoltage;
    }

    public void setSaturationCurrent(double saturationCurrent) {
        this.saturationCurrent = saturationCurrent * 1e-12;
    }

    public double getSaturationCurrent() {
        return saturationCurrent/1e-12;
    }

    @Override
    public List<Parameter> getParameters() {
        return List.of(
            Parameter.of("Thermal voltage",  this::getThermalVoltage, this::setThermalVoltage),
            Parameter.of("Saturation current (1e-12)", this::getSaturationCurrent, this::setSaturationCurrent)
        );
    }


    static class Drawable implements ElementDrawable {
        private final Vector2 dir  = new Vector2();
        private final Vector2 perp = new Vector2();
        private final Vector2 bodyStart = new Vector2();
        private final Vector2 bodyEnd   = new Vector2();

        @Override
        public void draw(ShapeRenderer shapes, Vector2 start, Vector2 end) {
            dir.set(end).sub(start);
            float fullLen = dir.len();
            if (fullLen <= 0f) return;
            dir.scl(1f / fullLen);

            float halfDistance = fullLen * 0.5f;
            perp.set(-dir.y, dir.x);

            float bodyHalfLength = Math.min(halfDistance * 0.9f,
                MathUtils.clamp(halfDistance / 3f, 3f, 10f));
            float leadLength = halfDistance - bodyHalfLength;

            bodyStart.set(start).add(dir.x * leadLength, dir.y * leadLength);
            bodyEnd.set(end).add(-dir.x * leadLength, -dir.y * leadLength);

            shapes.setColor(1, 1, 1, 1);

            shapes.rectLine(start.x, start.y, bodyStart.x, bodyStart.y, 3f);
            shapes.rectLine(end.x, end.y, bodyEnd.x, bodyEnd.y, 3f);

            float halfWidth = bodyHalfLength * 0.85f;

            float baseX1 = bodyStart.x + perp.x * halfWidth;
            float baseY1 = bodyStart.y + perp.y * halfWidth;
            float baseX2 = bodyStart.x - perp.x * halfWidth;
            float baseY2 = bodyStart.y - perp.y * halfWidth;

            shapes.rectLine(baseX1, baseY1, bodyEnd.x, bodyEnd.y, 3f);
            shapes.rectLine(baseX2, baseY2, bodyEnd.x, bodyEnd.y, 3f);
            shapes.rectLine(baseX1, baseY1, baseX2, baseY2, 3f);
            shapes.circle(baseX1, baseY1,1.5f, 10);
            shapes.circle(baseX2, baseY2,1.5f, 10);

            float cathodeX1 = bodyEnd.x + perp.x * halfWidth;
            float cathodeY1 = bodyEnd.y + perp.y * halfWidth;
            float cathodeX2 = bodyEnd.x - perp.x * halfWidth;
            float cathodeY2 = bodyEnd.y - perp.y * halfWidth;
            shapes.rectLine(cathodeX1, cathodeY1, cathodeX2, cathodeY2, 3f);
        }
    }
}
