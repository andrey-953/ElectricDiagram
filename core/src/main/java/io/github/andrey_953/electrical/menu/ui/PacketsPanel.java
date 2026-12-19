package io.github.andrey_953.electrical.menu.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import io.github.andrey_953.electrical.Drop;
import io.github.andrey_953.electrical.data.Base;
import io.github.andrey_953.electrical.data.GlobalContext;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;


public class PacketsPanel extends Table {
    private final GlobalContext context = Drop.context;

    public PacketsPanel() {
        setSkin(context.skin);

        for (Base.Entry<ElementsPacket> entry: context.packets.getIterable()){
            createEntry(entry);
        }
    }

    private void createEntry(Base.Entry<ElementsPacket> entry){
        CheckBox checkBox = new CheckBox(entry.entry.getName(), getSkin());
        checkBox.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                context.packets.changeStatus(
                    entry,
                    checkBox.isChecked()?
                        Base.Status.enable:
                        Base.Status.disable
                );
            }
        });
        checkBox.setChecked(
            entry.getStatus() == Base.Status.enable
        );
        checkBox.setDisabled(
            entry.getStatus() == Base.Status.failed ||
            entry.getStatus() == Base.Status.unavailable
        );

        add(checkBox).growX().row();
    }
}
