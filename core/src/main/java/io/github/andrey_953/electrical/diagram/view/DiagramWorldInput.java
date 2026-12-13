package io.github.andrey_953.electrical.diagram.view;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import io.github.andrey_953.electrical.diagram.Diagram;
import io.github.andrey_953.electrical.diagram.DiagramContext;
import io.github.andrey_953.electrical.electrical.element.Point;

public class DiagramWorldInput implements InputProcessor {
    private final DiagramContext context;
    private final Diagram diagram;
    private boolean isDragging = false;
    private final Vector2 mouse = new Vector2();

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
        mouse.set(sx, sy);

        if (button == Input.Buttons.LEFT) {
            start.set(toWorld(sx, sy));
            isDragging = true;
        };
//        if (button == Input.Buttons.RIGHT) return onRightDown(w);
        return false;
    }
    @Override
    public boolean touchDragged(int sx, int sy, int pointer) {
        mouse.set(sx, sy);
        return true;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
//        System.out.println(screenX+" "+screenY);
        mouse.set(screenX, screenY);
        return false;
    }

    private final Vector3 tmp = new Vector3();
    @Override
    public boolean scrolled(float amountX, float amountY) {
        if (amountY == 0f) return false;

        final OrthographicCamera camera = context.camera;

        tmp.set(mouse, 0);
        context.camera.unproject(tmp);
        final float worldXBefore = tmp.x;
        final float worldYBefore = tmp.y;

        float scrollFactor = 0.1f;
        float newZoom = camera.zoom + amountY * scrollFactor;
        newZoom = MathUtils.clamp(newZoom, 1f, 5);

        if (newZoom == context.camera.zoom) {
            return true;
        }
        camera.zoom = newZoom;
        camera.update();

        tmp.set(mouse, 0);
        camera.unproject(tmp);

        camera.position.add(
            worldXBefore - tmp.x,
            worldYBefore - tmp.y,
            0f
        );

        context.camera.update();

        return true;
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
