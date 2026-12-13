package io.github.andrey_953.electrical.electrical.element;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;

public interface ElementDrawable {
    public void draw(ShapeRenderer renderer, Vector2 start, Vector2 end);
}
