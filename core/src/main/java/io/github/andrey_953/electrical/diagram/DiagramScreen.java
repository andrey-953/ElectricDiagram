package io.github.andrey_953.electrical.diagram;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ButtonGroup;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

import java.util.List;
import java.util.function.Supplier;

import io.github.andrey_953.electrical.*;
import io.github.andrey_953.electrical.data.Base;
import io.github.andrey_953.electrical.diagram.diagram.Diagram;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.service.Service;
import io.github.andrey_953.electrical.electrical.components.CurrentSource;
import io.github.andrey_953.electrical.electrical.components.Diode;
import io.github.andrey_953.electrical.electrical.components.Resistor;
import io.github.andrey_953.electrical.electrical.components.VoltageSource;
import io.github.andrey_953.electrical.diagram.view.*;
import io.github.andrey_953.electrical.electrical.element.Element;
import io.github.andrey_953.electrical.electrical.element.ElementDrawable;
import io.github.andrey_953.electrical.electrical.element.ElementInfo;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;
import io.github.andrey_953.electrical.diagram.ui.UI;

public class DiagramScreen implements Screen {
    private final SelectionState selection = new SelectionState();

    private Array<ElementsPacket> packets;
    private DiagramContext context;
    private Diagram diagram;

    private OrthographicCamera camera;
    private Stage stage;
    private CircuitRenderer renderer;

    @Override
    public void show() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 500, 500);
        camera.update();

        diagram = new Diagram();

        context = new DiagramContext();
        packets = new Array<>();

        packets.add(defaultPacket());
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


        stage = new Stage(new ExtendViewport(750, 500));
        UI ui = new UI(context, stage, packets);
        stage.addActor(ui);

        Gdx.input.setInputProcessor(new InputMultiplexer(stage, context.input));

        initService();
    }

    private void addPackets(){
        for (Base.Entry<ElementsPacket> entry: Drop.context.packets.getIterable()){
            if (entry.getStatus() == Base.Status.enable){
                packets.add(entry.entry);
            }
        }
    }
    private void initService(){
        for (Base.Entry<Service> entry: Drop.context.services.getIterable()){
            if (entry.getStatus() == Base.Status.enable){
                entry.entry.init(context);
            }
        }
    }

    @Override
    public void render(float delta) {
        diagram.update();
        renderer.draw();
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        camera.viewportHeight  = (float) height /width*camera.viewportWidth;
        camera.update();

        stage.getViewport().update(width, height, true);
    }

    @Override public void pause()  { }
    @Override public void resume() { }
    @Override public void hide()   { Gdx.input.setInputProcessor(null); }

    @Override public void dispose() {
        renderer.dispose();
        stage.dispose();
    }

    private static ElementsPacket defaultPacket() {
        return packet("Basics", List.of(
                info("Resistor",       () -> new Resistor(1000f)),
                info("Voltage Source", () -> new VoltageSource(5f)),
                info("Current Source", () -> new CurrentSource(1e-3f)),
                info("Diode", () -> new Diode(1e-6f, 0.1f))
            ));
    }

    private static ElementInfo info(String name, Supplier<Element> factory) {
        return new ElementInfo() {
            @Override public String getName() { return name; }
            @Override public Element create() { return factory.get(); }
            @Override public ElementDrawable getDrawable() {return null;}
        };
    }

    private static ElementsPacket packet(String name, List<ElementInfo> els) {
        return new ElementsPacket() {
            @Override public String getName()     { return name; }
            @Override public List<ElementInfo> getElements() { return els; }
        };
    }
}
