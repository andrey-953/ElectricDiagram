package io.github.andrey_953.electrical.diagram.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import java.util.List;

import io.github.andrey_953.electrical.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;
import io.github.andrey_953.electrical.diagram.view.SelectionState;
import io.github.andrey_953.electrical.electrical.element.ElementInfo;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;

public class ElementsTable extends Table {

    private final Skin skin;
    private final SelectionState selection;
    private final DiagramContext context;

    public ElementsTable(DiagramContext context, List<ElementsPacket> packets) {
        this.context = context;
        this.skin = context.skin;
        this.selection = context.selection;
        build(packets);
    }

    private void build(List<ElementsPacket> packets) {
        top();
        for (ElementsPacket packet : packets) addPacket(packet);
    }

    private void addPacket(ElementsPacket packet) {
        Table header = new Table(skin);
        header.add(new Label(packet.getName(), skin)).left();
        add(header).grow().padTop(8).padBottom(4).row();

        for (ElementInfo info : packet.getElements()) {
            TextButton btn = new TextButton(info.getName(), skin, "toggle");
            btn.addListener(new ChangeListener() {
                @Override public void changed(ChangeEvent e, Actor a) {
                    if (!btn.isChecked()) return;
                    selection.info(info);
                    context.mode = PlacementMode.PLACE_ELEMENT;
                }
            });
            add(btn).fillX().pad(2).row();
            context.modeGroup.add(btn);
        }
    }

//    public void clearSelection() {
//        for (TextButton btn : context.modeGroup.getButtons()) {
//            if (btn.isChecked()) btn.setChecked(false);
//        }
//    }
}
