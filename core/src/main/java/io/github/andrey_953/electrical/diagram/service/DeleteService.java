package io.github.andrey_953.electrical.diagram.service;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import io.avaje.spi.ServiceProvider;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;

@ServiceProvider(Service.class)
public class DeleteService extends InputAdapter implements Service {
    private DiagramContext context;
    @Override
    public void init(DiagramContext context) {
        context.input.addProcessor(this);
        this.context = context;
    }

    @Override
    public boolean keyDown(int keycode) {
        switch (keycode){
            case Input.Keys.DEL:
            case Input.Keys.FORWARD_DEL:
                if (context.selection.hasContainer()){
                    context.diagram.remove(
                        context.selection.getContainer()
                    );
                    context.selection.clear();
                    return true;
                }
                return false;
        }
        return false;
    }
}
