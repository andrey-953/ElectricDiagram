package io.github.andrey_953.electrical.diagram.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import java.util.List;

import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import io.github.andrey_953.electrical.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.view.SelectionState;
import io.github.andrey_953.electrical.element.ElementInfo;
import io.github.andrey_953.electrical.element.ElementsPacket;

public class ElementsTable extends Table {
    public interface Listener {
        void onElementSelected(ElementInfo info);
    }

    private final Skin skin;
    private final SelectionState selection;
    private final Listener listener;
    private final ButtonGroup<TextButton> group = new ButtonGroup<>();

    public ElementsTable(DiagramContext context, List<ElementsPacket> packets, Listener listener) {
        this.skin = context.skin;
        this.selection = context.selection;
        this.listener = listener;
        group.setMinCheckCount(0);
        group.setMaxCheckCount(1);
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
            TextButton btn = new TextButton(info.getName(), skin){
                @Override
                protected Drawable getBackgroundDrawable() {
                    return super.getBackgroundDrawable();
                }
            };
            btn.addListener(new ChangeListener() {
                @Override public void changed(ChangeEvent e, Actor a) {
                    if (!btn.isChecked()) return;
                    selection.info(info);
                    listener.onElementSelected(info);
                }
            });
            group.add(btn);
            add(btn).fillX().pad(2).row();
        }
    }

    public void clearSelection() {
        for (TextButton btn : group.getButtons()) {
            if (btn.isChecked()) btn.setChecked(false);
        }
    }
}
