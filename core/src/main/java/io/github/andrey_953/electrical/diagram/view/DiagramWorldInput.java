package io.github.andrey_953.electrical.diagram.view;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import io.github.andrey_953.electrical.diagram.Diagram;
import io.github.andrey_953.electrical.diagram.DiagramContext;
import io.github.andrey_953.electrical.element.Point;

public class DiagramWorldInput implements InputProcessor {
    private final DiagramContext context;
    private final Diagram diagram;
    private boolean isDragging = false;

    public DiagramWorldInput(DiagramContext context) {
        this.context = context;
        this.diagram = context.diagram;
    }

    private final Vector3 vec3 = new Vector3();
    private final Vector2 vec2 = new Vector2();
    private Vector2 toWorld(float x, float y){
        vec3.set(x, y, 0);
        context.camera.unproject(vec3);
        return vec2.set(vec3.x, vec3.y);
    }

    private final Vector2 start = new Vector2();
    @Override
    public boolean touchDown(int sx, int sy, int pointer, int button) {
        Vector2 w = toWorld(sx, sy);
        if (button == Input.Buttons.LEFT) {
            start.set(w);
            isDragging = true;
        };
//        if (button == Input.Buttons.RIGHT) return onRightDown(w);
        return false;
    }
    @Override
    public boolean touchDragged(int sx, int sy, int pointer) {
        if (isDragging) return false;
        Vector2 w = toWorld(sx, sy);
        return true;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }

    @Override
    public boolean touchUp(int sx, int sy, int pointer, int button) {
        if (button != Input.Buttons.LEFT || !isDragging) return false;
        Vector2 w = toWorld(sx, sy);
        Point end = diagram.findPoint(w, 10);
        if (end == null) end = context.diagram.createPoint(w);
        Point from = diagram.findPoint(start, 10);
        if (from == null) from = context.diagram.createPoint(start);
        if (from != null && end != from){
            context.diagram.createElement(context.selection.getInfo(), from, end);
            isDragging = false;
        }
        return true;
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean keyDown(int keycode) {
        switch (keycode) {
            case Input.Keys.DEL:
//            case Input.Keys.FORWARD_DEL: deleteSelected();  return true;
//            case Input.Keys.ESCAPE:      selection.clear(); return true;
        }
        return false;
    }

    @Override
    public boolean keyUp(int keycode) {
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }
}
