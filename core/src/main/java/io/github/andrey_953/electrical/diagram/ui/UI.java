package io.github.andrey_953.electrical.diagram.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import java.util.List;

import io.github.andrey_953.electrical.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;
import io.github.andrey_953.electrical.element.ElementsPacket;

public class UI extends Table {
    private final Skin skin;
    private final Stage stage;
    private final ElementsTable elementsTable;
    private final TextButton selectBtn, pointBtn;
    private final DiagramContext context;

    public UI(DiagramContext context, Stage stage, List<ElementsPacket> packets) {
        this.context = context;
        this.skin = context.skin;
        this.stage = stage;

        this.elementsTable = new ElementsTable(context, packets);

        this.selectBtn = createModeButton("Select", () -> context.mode = PlacementMode.SELECT);
        this.pointBtn  = createModeButton("Point",  () -> context.mode = PlacementMode.PLACE_POINT);

        build(context);
    }

    private TextButton createModeButton(String label, Runnable action) {
        TextButton btn = new TextButton(label, skin, "toggle");
        btn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent e, Actor a) {
                if (!btn.isChecked()) return;
                action.run();
            }
        });
        context.modeGroup.add(btn);
        System.out.println(btn.getButtonGroup());
        return btn;
    }

    private void build(DiagramContext context) {
        setFillParent(true);

        Table right = new Table(skin);
        right.setBackground("background");
        right.add(buildRightPanel(context)).colspan(2).grow().row();
        right.add(selectBtn).pad(2).growX();
        right.add(pointBtn).pad(2).growX();

        Widget world = new Widget();
        world.addCaptureListener(new InputListener(){
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                stage.setScrollFocus(null);
                return false;
            }
        });

        SplitPane pane = new SplitPane(world, right, false, skin);
        add(pane).grow();
    }

    private Actor buildRightPanel(DiagramContext context) {
        Table elements = new Table(skin);
        elements.setBackground("background");
        elements.add(new Label("Elements", skin)).center().pad(4).row();

        ScrollPane paletteScroll = new ScrollPane(elementsTable, skin);
        paletteScroll.setFadeScrollBars(false);
        paletteScroll.setScrollingDisabled(true, false);
        elements.add(paletteScroll).grow();

        return new SplitPane(new ParametersPanel(context), elements, true, skin);
    }
}
