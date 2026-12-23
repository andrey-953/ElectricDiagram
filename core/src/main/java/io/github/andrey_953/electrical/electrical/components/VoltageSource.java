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
public class VoltageSource extends Element {
    private double emf = 1;
    private double resistance = 1;

    @Override
    public double getAmpere(double u) {
        return (u - emf) / resistance;
    }

    @Override
    public double getDerivativeAmpere(double u) {
        return 1 / resistance;
    }

    @Override
    public List<Parameter> getParameters() {
        return List.of(
            Parameter.of("EMF", this::getEmf, this::setEmf),
            Parameter.of("resistance", this::getResistance, this::setResistance)
        );
    }

    public void setResistance(double resistance) {
        if (resistance <= 0){
            throw new IllegalStateException("Resistance must be > 0");
        }
        this.resistance = resistance;
    }

    static class Drawable implements ElementDrawable {
        private final Vector2 halfAxis = new Vector2();

        @Override
        public void draw(ShapeRenderer shapes, Vector2 start, Vector2 end) {
            halfAxis.set(start).sub(end).scl(0.5f);
            float halfDistance = halfAxis.len();
            float bodyHalfLength = MathUtils.clamp(halfDistance / 3f, 3f, 10f);
            halfAxis.limit(halfDistance - bodyHalfLength);

            shapes.setColor(1, 1, 1, 1);

            shapes.rectLine(start.x, start.y, start.x - halfAxis.x, start.y - halfAxis.y, 3f);

            float x = start.x - halfAxis.x;
            float y = start.y - halfAxis.y;
            float crossX = halfAxis.y;
            float crossY = -halfAxis.x;
            float crossLen = (float) Math.sqrt(crossX * crossX + crossY * crossY);
            crossX /= crossLen;
            crossY /= crossLen;
            crossX *= bodyHalfLength * 2;
            crossY *= bodyHalfLength * 2;

            shapes.rectLine(x + crossX / 2, y + crossY / 2, x - crossX / 2, y - crossY / 2, 3f);

            shapes.rectLine(end.x, end.y, end.x + halfAxis.x, end.y + halfAxis.y, 3f);

            x = end.x + halfAxis.x;
            y = end.y + halfAxis.y;
            shapes.rectLine(x + crossX, y + crossY, x - crossX, y - crossY, 3f);
        }
    }
}
