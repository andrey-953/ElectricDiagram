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
public class Resistor extends Element {
    private double resistance;

    public Resistor() {
        this.resistance = 1;
    }

    @Override
    public double getAmpere(double u) {
        return u / resistance;
    }
    @Override
    public double getDerivativeAmpere(double u) {
        return 1f / resistance;
    }

    @Override
    public List<Parameter> getParameters() {
        return List.of(
            Parameter.of("Resistance", this::getResistance, this::setResistance)
        );
    }

    public void setResistance(double resistance) {
        if (resistance <= 0){
            throw new IllegalStateException("Resistance must be > 0");
        }
        this.resistance = resistance;
    }

    static class Drawable implements ElementDrawable{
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

            float bodyHalfLength = halfDistance * 0.5f;
            float leadLength = halfDistance - bodyHalfLength;

            bodyStart.set(start).add(dir.x * leadLength, dir.y * leadLength);
            bodyEnd.set(end).add(-dir.x * leadLength, -dir.y * leadLength);

            shapes.setColor(1, 1, 1, 1);

            shapes.rectLine(start.x, start.y, bodyStart.x, bodyStart.y, 3f);
            shapes.rectLine(end.x, end.y, bodyEnd.x, bodyEnd.y, 3f);

            float halfBodyWidth = Math.min(bodyHalfLength/2, 10f);

            float c1x = bodyStart.x + perp.x * halfBodyWidth, c1y = bodyStart.y + perp.y * halfBodyWidth;
            float c2x = bodyEnd.x   + perp.x * halfBodyWidth, c2y = bodyEnd.y   + perp.y * halfBodyWidth;
            float c3x = bodyEnd.x   - perp.x * halfBodyWidth, c3y = bodyEnd.y   - perp.y * halfBodyWidth;
            float c4x = bodyStart.x - perp.x * halfBodyWidth, c4y = bodyStart.y - perp.y * halfBodyWidth;

            shapes.rectLine(c1x, c1y, c2x, c2y, 3f);
            shapes.rectLine(c2x, c2y, c3x, c3y, 3f);
            shapes.rectLine(c3x, c3y, c4x, c4y, 3f);
            shapes.rectLine(c4x, c4y, c1x, c1y, 3f);
            shapes.circle(c1x, c1y,1.5f, 10);
            shapes.circle(c2x, c2y,1.5f, 10);
            shapes.circle(c3x, c3y,1.5f, 10);
            shapes.circle(c4x, c4y,1.5f, 10);
        }
    }
}
