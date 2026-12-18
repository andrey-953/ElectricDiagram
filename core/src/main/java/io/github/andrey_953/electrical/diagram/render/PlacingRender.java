package io.github.andrey_953.electrical.diagram.render;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import io.github.andrey_953.electrical.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.service.PlacingService;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;
import io.github.andrey_953.electrical.diagram.view.RenderService;
import io.github.andrey_953.electrical.electrical.element.ElementDrawable;

public class PlacingRender implements RenderService {
    private final DiagramContext context;
    private final PlacingService placing;

    public PlacingRender(DiagramContext context, PlacingService placing) {
        this.context = context;
        this.placing = placing;
    }

    @Override
    public void draw(ShapeRenderer renderer) {
        if (context.mode != PlacementMode.PLACE_ELEMENT){
            return;
        }

        if (placing.isDrag()){
            renderer.setColor(1, 1, 0, 1);

            Vector2 end = placing.getNearestPoint() != null?
                context.diagram.getPosition(placing.getNearestPoint()):
                placing.getCurrent();

            ElementDrawable drawable = context.selection
                .getInfo().getDrawable();
            if (drawable != null){
                drawable.draw(
                    renderer,
                    placing.getStart(),
                    end
                );
            }else{
                renderer.setColor(1, 1, 0, 1);
                renderer.rectLine(
                    placing.getStart(),
                    end,
                    3
                );
            }
        }else if (placing.getNearestPoint() != null){
            renderer.setColor(1, 1, 0, 1);
            renderer.rectLine(
                placing.getCurrent(),
                context.diagram.getPosition(placing.getNearestPoint()),
                3
            );
        }
    }
}
