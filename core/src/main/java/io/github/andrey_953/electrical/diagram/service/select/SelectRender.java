package io.github.andrey_953.electrical.diagram.service.select;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import io.github.andrey_953.electrical.diagram.view.RenderService;

public class SelectRender implements RenderService {
    private final SelectService service;

    public SelectRender(SelectService service) {
        this.service = service;
    }

    @Override
    public void draw(ShapeRenderer renderer) {
        if (service.isActive()){
            renderer.setColor(0,1,0, 0.2f);
            Rectangle rectangle = service.rectangle;
            renderer.rect(
                rectangle.x,
                rectangle.y,
                rectangle.width,
                rectangle.height
            );
        }
    }
}
