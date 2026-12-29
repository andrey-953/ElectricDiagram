package io.github.andrey_953.electrical.diagram.ui;

import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;

public class UI extends Table {
    private final Skin skin;
    private final Stage stage;
    private final TextButton selectBtn, pointBtn;
    private final DiagramContext context;
    private final DockPanels panels;

    public UI(DiagramContext context, Stage stage) {
        this.context = context;
        this.skin = context.skin;
        this.stage = stage;

        panels = new DockPanels(context);
        selectBtn = createModeButton("Select", () -> context.mode = PlacementMode.SELECT);
        pointBtn  = createModeButton("Move",  () -> context.mode = PlacementMode.MOVE);

        build();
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
        return btn;
    }

    private void build() {
        setFillParent(true);

        Table right = new Table(skin);
        right.setBackground("background");
        right.add(panels).colspan(2).grow().row();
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

    public void addDockPanel(String name, Actor actor){
        panels.addPanel(name, actor);
    }
}
