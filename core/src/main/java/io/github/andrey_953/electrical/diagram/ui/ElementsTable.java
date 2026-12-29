package io.github.andrey_953.electrical.diagram.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import com.badlogic.gdx.utils.Array;
import io.avaje.spi.ServiceProvider;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.service.Service;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;
import io.github.andrey_953.electrical.diagram.view.SelectionState;
import io.github.andrey_953.electrical.electrical.element.ElementInfo;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;

@ServiceProvider(Service.class)
public class ElementsTable extends Table implements Service {

    private Skin skin;
    private SelectionState selection;
    private DiagramContext context;

    @Override
    public void init(DiagramContext context) {
        context.ui.addDockPanel("Elements", this);
        clear();

        this.context = context;
        this.skin = context.skin;
        this.selection = context.selection;
        build(context.packets);
    }

    private void build(Array<ElementsPacket> packets) {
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
                    context.mode = PlacementMode.PLACE;
                }
            });
            add(btn).fillX().pad(2).row();
            context.modeGroup.add(btn);
        }
    }
}
