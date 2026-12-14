package io.github.andrey_953.electrical.diagram.render;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import io.github.andrey_953.electrical.diagram.service.PlacingService;
import io.github.andrey_953.electrical.diagram.view.RenderService;

public class PlacingRender implements RenderService {
    private final PlacingService placing;

    public PlacingRender(PlacingService placing) {
        this.placing = placing;
    }

    @Override
    public void draw(ShapeRenderer renderer) {
        if (placing.isDrag()){
            renderer.setColor(1, 1, 0, 1);

            renderer.rectLine(
                placing.getStart(),
                placing.getCurrent(),
                6
            );
        }
    }
}
