package io.github.andrey_953.electrical.diagram.view;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import io.github.andrey_953.electrical.diagram.ui.input.PlacingElement;

public class PlacingRender {
    private final PlacingElement placing;

    public PlacingRender(PlacingElement placing) {
        this.placing = placing;
    }

    public void render(ShapeRenderer renderer){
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
