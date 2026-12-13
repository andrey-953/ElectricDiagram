package io.github.andrey_953.electrical.diagram;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

import java.util.List;
import java.util.function.Supplier;

import io.github.andrey_953.electrical.*;
import io.github.andrey_953.electrical.components.CurrentSource;
import io.github.andrey_953.electrical.components.Diode;
import io.github.andrey_953.electrical.components.Resistor;
import io.github.andrey_953.electrical.components.VoltageSource;
import io.github.andrey_953.electrical.diagram.view.*;
import io.github.andrey_953.electrical.element.Element;
import io.github.andrey_953.electrical.element.ElementDrawable;
import io.github.andrey_953.electrical.element.Point;
import io.github.andrey_953.electrical.element.ElementInfo;
import io.github.andrey_953.electrical.element.ElementsPacket;
import io.github.andrey_953.electrical.diagram.ui.UI;

public class DiagramScreen implements Screen {

    private ElectricalNetwork network;
    private final SelectionState selection = new SelectionState();
    private final List<ElementsPacket> packets = defaultPackets();

    private ElementInfo activeElementInfo;

    private DiagramContext context;
    private ElementsLocation location;
    private OrthographicCamera camera;
    private Stage stage;
    private UI ui;
    private CircuitRenderer renderer;
    private final Vector3 tmp = new Vector3();

    // =============================================================
    // Screen
    // =============================================================
    @Override public void show() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        camera.position.set(Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f, 0);
        camera.update();

        location = new ElementsLocation();

        context = new DiagramContext();
        context.skin      = Drop.context.skin;
        context.selection = selection;
        context.network   = new ElectricalNetwork();
        context.location  = location;
        context.camera    = camera;
        context.diagram = new Diagram(context.network);
        InputProcessor worldInput = new DiagramWorldInput(context);

        network = context.network;

        renderer = new CircuitRenderer(context);

        stage = new Stage(new ExtendViewport(750, 500));
        ui = new UI(context, stage, packets, new UI.Listener() {
            @Override public void onSelectMode()  { context.mode = PlacementMode.SELECT;      activeElementInfo = null; }
            @Override public void onPointMode()   { context.mode = PlacementMode.PLACE_POINT; activeElementInfo = null; }
            @Override public void onElementSelected(ElementInfo info) {
                context.mode = PlacementMode.PLACE_ELEMENT;
                activeElementInfo = info;
            }
        });
        stage.addActor(ui);

        Gdx.input.setInputProcessor(new InputMultiplexer(stage, worldInput));
    }

    @Override public void render(float delta) {
        stepSolve();
        renderer.draw();
        stage.act(delta);
        stage.draw();
    }

    @Override public void resize(int w, int h) {
        camera.viewportWidth  = w;
        camera.viewportHeight = h;
        camera.position.set(w / 2f, h / 2f, 0);
        camera.update();
        stage.getViewport().update(w, h, true);
    }

    @Override public void pause()  { }
    @Override public void resume() { }
    @Override public void hide()   { Gdx.input.setInputProcessor(null); }

    @Override public void dispose() {
        renderer.dispose();
        stage.dispose();
    }

    private void stepSolve() {
        // фиксированное число итераций на кадр — стабильнее, чем busy-loop
        for (int i = 0; i < 10; i++) network.update();
    }

    // =============================================================
    // Утилиты
    // =============================================================
    private Vector2 world(int sx, int sy) {
        tmp.set(sx, sy, 0);
        camera.unproject(tmp);
        return new Vector2(tmp.x, tmp.y);
    }

    // =============================================================
    // Палитра
    // =============================================================
    private static List<ElementsPacket> defaultPackets() {
        return List.of(
            packet("Basics", List.of(
                info("Resistor",       () -> new Resistor(1000f), null),
                info("Voltage Source", () -> new VoltageSource(5f), null),
                info("Current Source", () -> new CurrentSource(1e-3f), null),
                info("Diode", () -> new Diode(1e-6f, 0.1f), "diode.png")
            ))
        );
    }

    private static ElementInfo info(String name, Supplier<Element> factory, String file) {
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
