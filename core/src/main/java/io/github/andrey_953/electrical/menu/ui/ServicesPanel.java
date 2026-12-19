package io.github.andrey_953.electrical.menu.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import io.github.andrey_953.electrical.Drop;
import io.github.andrey_953.electrical.data.GlobalContext;
import io.github.andrey_953.electrical.data.ServiceBase;

public class ServicesPanel extends Table {
    private final GlobalContext context = Drop.context;

    public ServicesPanel() {
        setSkin(context.skin);

        for (ServiceBase.ServiceEntry entry: context.services.getEntries()){
            createEntry(entry);
        }
    }

    private void createEntry(ServiceBase.ServiceEntry entry){
        CheckBox checkBox = new CheckBox(entry.service.name(), getSkin());
        checkBox.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                context.services.changeStatus(
                    entry,
                    checkBox.isChecked()
                );
            }
        });
        checkBox.setChecked(
            entry.getStatus() == ServiceBase.EntryStatus.enable
        );

        add(checkBox).growX().row();
    }
}
