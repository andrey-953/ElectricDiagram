package io.github.andrey_953.electrical.diagram.service.placing;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import io.avaje.spi.ServiceProvider;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.service.Service;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;
import io.github.andrey_953.electrical.electrical.element.Point;
import lombok.Getter;

@ServiceProvider(Service.class)
public class PlacingService extends InputAdapter implements Service {
    private DiagramContext context;
    @Getter
    private boolean isDrag = false;
    @Getter private final Vector2 start = new Vector2();
    @Getter private final Vector2 current = new Vector2();
    private final Vector3 tmp = new Vector3();
    @Getter private Point nearestPoint;

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (context.mode != PlacementMode.PLACE){
            return false;
        }
        if (isDrag || button != Input.Buttons.LEFT){
            return false;
        }
        tmp.set(screenX, screenY, 0);
        context.camera.unproject(tmp);

        start.set(tmp.x, tmp.y);
        nearestPoint = context.diagram.searcher.findPoint(start, 15);

        current.set(start);
        if (nearestPoint != null){
            start.set(
                context.diagram
                    .getPosition(nearestPoint)
            );
        }


        isDrag = true;
        return true;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        tmp.set(screenX, screenY, 0);
        context.camera.unproject(tmp);
        current.set(tmp.x, tmp.y);

        nearestPoint = context.diagram.searcher.findPoint(current, 15);
        return isDrag;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        tmp.set(screenX, screenY, 0);
        context.camera.unproject(tmp);
        current.set(tmp.x, tmp.y);

        nearestPoint = context.diagram.searcher.findPoint(current, 15);
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        if (!isDrag){
            return false;
        }
        isDrag = false;

        tmp.set(screenX, screenY, 0);
        context.camera.unproject(tmp);
        current.set(tmp.x, tmp.y);

        Point from = context.diagram.searcher.findPoint(start, 15);
        if (from == null){
            from = context.diagram.createPoint(start);
        }
        nearestPoint = context.diagram.searcher.findPoint(current, 15);
        if (nearestPoint == null){
            nearestPoint = context.diagram.createPoint(current);
        }
        if (nearestPoint == from){
            return false;
        }
        context.diagram.createElement(
            context.selection.getInfo(),
            from, nearestPoint
        );
        return true;
    }

    @Override
    public void init(DiagramContext context) {
        this.context = context;
        context.input.addProcessor(this);
        context.renderer.addRender(
            new PlacingRender(
                context,
                this
            )
        );
    }
}
