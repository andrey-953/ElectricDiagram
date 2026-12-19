package io.github.andrey_953.electrical.menu.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import io.github.andrey_953.electrical.Drop;
import io.github.andrey_953.electrical.data.Base;
import io.github.andrey_953.electrical.data.GlobalContext;
import io.github.andrey_953.electrical.diagram.service.Service;

public class ServicesPanel extends Table {
    private final GlobalContext context = Drop.context;

    public ServicesPanel() {
        setSkin(context.skin);

        for (Base.Entry<Service> entry: context.services.getIterable()){
            createEntry(entry);
        }
    }

    private void createEntry(Base.Entry<Service> entry){
        CheckBox checkBox = new CheckBox(entry.entry.name(), getSkin());
        checkBox.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                context.services.changeStatus(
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
