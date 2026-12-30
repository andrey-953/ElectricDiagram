package io.github.andrey_953.electrical.diagram;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ButtonGroup;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

import io.github.andrey_953.electrical.*;
import io.github.andrey_953.electrical.data.Base;
import io.github.andrey_953.electrical.diagram.diagram.Diagram;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.service.Service;
import io.github.andrey_953.electrical.diagram.view.*;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;
import io.github.andrey_953.electrical.diagram.ui.UI;

public class DiagramScreen implements Screen {
    private final SelectionState selection = new SelectionState();

    private DiagramContext context;
    private Diagram diagram;

    private OrthographicCamera camera;
    private CircuitRenderer renderer;

    @Override
    public void show() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 500, 500);
        camera.update();

        diagram = new Diagram();

        context = new DiagramContext();
        context.packets = new Array<>();

        addPackets();

        context.modeGroup = new ButtonGroup<>();
        context.modeGroup.setMaxCheckCount(1);
        context.modeGroup.setMinCheckCount(1);
        context.modeGroup.setUncheckLast(true);

        context.skin      = Drop.context.skin;
        context.selection = selection;
        context.camera    = camera;
        context.diagram = diagram;
        context.input = new InputMultiplexer();

        renderer = new CircuitRenderer(context);
        context.renderer  = renderer;


        context.stage = new Stage(new ExtendViewport(750, 500));
        context.ui = new UI(context);
        context.stage.addActor(context.ui);

        Gdx.input.setInputProcessor(new InputMultiplexer(context.stage, context.input));

        initService();
    }

    private void addPackets(){
        for (Base.Entry<ElementsPacket> entry: Drop.context.packets.getIterable()){
            if (entry.getStatus() == Base.Status.enable){
                context.packets.add(entry.entry);
            }
        }
    }
    private void initService(){
        for (Base.Entry<Service> entry: Drop.context.services.getIterable()){
            if (entry.getStatus() == Base.Status.enable){
                Gdx.app.debug("DiagramScreen", "Init service: "+entry.entry.name());
                entry.entry.init(context);
            }
        }
    }

    @Override
    public void render(float delta) {
        diagram.update();
        renderer.draw();
        context.stage.act(delta);
        context.stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        camera.viewportHeight  = (float) height /width*camera.viewportWidth;
        camera.update();

        context.stage.getViewport().update(width, height, true);
    }

    @Override public void pause()  { }
    @Override public void resume() { }
    @Override public void hide()   { Gdx.input.setInputProcessor(null); }

    @Override
    public void dispose() {
        renderer.dispose();
        context.stage.dispose();
    }
}
