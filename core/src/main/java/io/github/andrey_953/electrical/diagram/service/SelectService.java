package io.github.andrey_953.electrical.diagram.service;

import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import io.avaje.spi.ServiceProvider;
import io.github.andrey_953.electrical.diagram.diagram.Diagram;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;

@ServiceProvider(Service.class)
public class SelectService extends InputAdapter implements Service{
    private DiagramContext context;
    private final Vector3 vec3 = new Vector3();
    private final Vector2 vec2 = new Vector2();

    @Override
    public void init(DiagramContext context) {
        context.input.addProcessor(this);
        this.context = context;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (context.mode != PlacementMode.SELECT){
            return false;
        }
        vec3.set(screenX, screenY, 0);
        context.camera.unproject(vec3);

        vec2.set(vec3.x, vec3.y);
        Diagram.ElementContainer element = context.diagram.searcher.findElement(vec2, 15);

        if (element == null){
            return false;
        }

        context.selection.selectElement(element);
        return true;
    }
}
