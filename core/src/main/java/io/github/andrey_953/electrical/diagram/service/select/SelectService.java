package io.github.andrey_953.electrical.diagram.service.select;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import io.avaje.spi.ServiceProvider;
import io.github.andrey_953.electrical.diagram.diagram.Diagram;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.service.Service;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;

@ServiceProvider(Service.class)
public class SelectService extends InputAdapter implements Service{
    private DiagramContext context;
    final Vector3 vec3 = new Vector3();
    final Vector2 start = new Vector2();
    final Rectangle rectangle = new Rectangle();
    int pointer = -1;

    @Override
    public void init(DiagramContext context) {
        context.input.addProcessor(this);
        context.renderer.addRender(new SelectRender(this));
        this.context = context;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button != Input.Buttons.LEFT){
            return false;
        }
        if (context.mode != PlacementMode.SELECT){
            return false;
        }
        vec3.set(screenX, screenY, 0);
        context.camera.unproject(vec3);
        start.set(vec3.x, vec3.y);

        rectangle.x = start.x;
        rectangle.y = start.y;
        rectangle.width = 0;
        rectangle.height = 0;

        Diagram.ElementContainer element = context.diagram.searcher.findElement(start, 15);

        this.pointer = pointer;
//        if (element != null){
        context.selection.selectElement(element);
//        }
        return true;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        if (this.pointer != pointer){
            return false;
        }
        vec3.set(screenX, screenY, 0);
        context.camera.unproject(vec3);

        updateRectangle(vec3.x, vec3.y);

        return true;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        if (this.pointer != pointer){
            return false;
        }
        this.pointer = -1;
        vec3.set(screenX, screenY, 0);
        context.camera.unproject(vec3);

        updateRectangle(vec3.x, vec3.y);

        if (rectangle.width == 0 && rectangle.height == 0){
            return true;
        }

        context.selection.selectElements(
            context.diagram.searcher.findElements(
                rectangle
            )
        );

        return true;
    }

    public boolean isActive(){
        return pointer != -1;
    }

    private void updateRectangle(float x, float y) {
        rectangle.set(
            Math.min(start.x, x),
            Math.min(start.y, y),
            Math.abs(x - start.x),
            Math.abs(y - start.y)
        );
    }
}
