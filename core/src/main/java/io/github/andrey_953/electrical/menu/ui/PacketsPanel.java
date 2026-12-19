package io.github.andrey_953.electrical.menu.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import io.github.andrey_953.electrical.Drop;
import io.github.andrey_953.electrical.data.GlobalContext;
import io.github.andrey_953.electrical.data.PacketsBase;

public class PacketsPanel extends Table {
    private final GlobalContext context = Drop.context;

    public PacketsPanel() {
        setSkin(context.skin);

        for (PacketsBase.PacketsEntry entry: context.packets.getEntries()){
            createEntry(entry);
        }
    }

    private void createEntry(PacketsBase.PacketsEntry entry){
        CheckBox checkBox = new CheckBox(entry.packet.getName(), getSkin());
        checkBox.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                context.packets.changeStatus(
                    entry,
                    checkBox.isChecked()
                );
            }
        });
        checkBox.setChecked(
            entry.getStatus() == PacketsBase.PacketsStatus.enable
        );

        add(checkBox).growX().row();
    }
}
