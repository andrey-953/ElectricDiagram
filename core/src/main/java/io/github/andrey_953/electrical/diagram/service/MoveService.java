package io.github.andrey_953.electrical.diagram.service;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import io.avaje.spi.ServiceProvider;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;

@ServiceProvider(Service.class)
public class MoveService implements Service{

    @Override
    public void init(DiagramContext context) {
        context.input.addProcessor(new InputAdapter(){
            private final Vector2 mouse = new Vector2();
            private final Vector3 tmp = new Vector3();
            private int pointer = -1;
            @Override
            public boolean touchDown(int screenX, int screenY, int pointer, int button) {
                if (this.pointer != -1){
                    return false;
                }
                if (button != Input.Buttons.RIGHT){
                    if (context.mode != PlacementMode.MOVE || button!=Input.Buttons.LEFT){
                        return false;
                    }
                }
                this.pointer = pointer;

                tmp.set(screenX, screenY, 0);
                context.camera.unproject(tmp);

                mouse.set(tmp.x, tmp.y);
                return true;
            }

            @Override
            public boolean touchDragged(int screenX, int screenY, int pointer) {
                if (this.pointer != pointer){
                    return false;
                }
                tmp.set(screenX, screenY, 0);
                context.camera.unproject(tmp);

                context.camera.position.add(
                    mouse.x - tmp.x,
                    mouse.y - tmp.y,
                    0
                );
                return true;
            }

            @Override
            public boolean touchUp(int screenX, int screenY, int pointer, int button) {
                if (this.pointer != pointer){
                    return false;
                }
                this.pointer = -1;

                tmp.set(screenX, screenY, 0);
                context.camera.unproject(tmp);

                context.camera.position.add(
                    mouse.x - tmp.x,
                    mouse.y - tmp.y,
                    0
                );
                return true;
            }
        });
    }
}
