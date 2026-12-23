package io.github.andrey_953.electrical.diagram.ui;

import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import com.badlogic.gdx.utils.Array;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;

public class UI extends Table {
    private final Skin skin;
    private final Stage stage;
    private final TextButton selectBtn, pointBtn;
    private final DiagramContext context;
    private final Array<ElementsPacket> packets;
    private Cell<?> splitCell;

    public UI(DiagramContext context, Stage stage, Array<ElementsPacket> packets) {
        this.context = context;
        this.skin = context.skin;
        this.stage = stage;
        this.packets = packets;

        this.selectBtn = createModeButton("Select", () -> context.mode = PlacementMode.SELECT);
        this.pointBtn  = createModeButton("Move",  () -> context.mode = PlacementMode.MOVE);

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
        return btn;
    }

    private void build(DiagramContext context) {
        setFillParent(true);

        Table right = new Table(skin);
        right.setBackground("background");
        splitCell = right.add().colspan(2).grow();
        right.row();
        right.add(selectBtn).pad(2).growX();
        right.add(pointBtn).pad(2).growX();
        buildRightPanel(context);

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

    private void buildRightPanel(DiagramContext context) {
        addDockPanel("Elements", new ElementsTable(context, packets));
        addDockPanel("Parameters", new ParametersPanel(context));
    }

    public void addDockPanel(String name, Actor actor){
        Table panel = new Table(skin);
        panel.add(name).growX().center().row();
        ScrollPane scroll = new ScrollPane(actor, skin);
        panel.add(scroll).grow();
        scroll.setFadeScrollBars(false);
        scroll.setScrollingDisabled(true, false);

        if (splitCell.getActor() == null){
            splitCell.setActor(
                panel
            );
        }else{
            splitCell.setActor(
                new SplitPane(
                    panel,
                    splitCell.getActor(),
                    true,
                    skin
                )
            );
        }
    }
}
