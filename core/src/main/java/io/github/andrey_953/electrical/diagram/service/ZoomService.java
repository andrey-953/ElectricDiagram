package io.github.andrey_953.electrical.diagram.service;

import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import io.avaje.spi.ServiceProvider;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;

@ServiceProvider(Service.class)
public class ZoomService implements InputProcessor, Service {
    private DiagramContext context;
    private final Vector2 mouse = new Vector2();

    @Override
    public boolean touchDown(int sx, int sy, int pointer, int button) {
        mouse.set(sx, sy);
        return false;
    }
    @Override
    public boolean touchDragged(int sx, int sy, int pointer) {
        mouse.set(sx, sy);
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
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
        return false;
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean keyDown(int keycode) {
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

    @Override
    public void init(DiagramContext context) {
        this.context = context;
        context.input.addProcessor(this);
    }
}
