package io.github.andrey_953.electrical.diagram.view;

import com.badlogic.gdx.Gdx;
import io.github.andrey_953.electrical.diagram.diagram.Diagram;
import io.github.andrey_953.electrical.electrical.element.ElementInfo;
import lombok.Getter;

public class SelectionState {
    @Getter private Diagram.ElementContainer container;
    @Getter private ElementInfo info;

    public void selectElement(Diagram.ElementContainer container){
        Gdx.app.debug("SelectionState", "Select element: "+container.info.getName());
//        clear();
        this.container = container;
    }

    public void info(ElementInfo info){
        Gdx.app.debug("SelectionState", "Select info: "+info.getName());
//        clear();
        this.info = info;
    }

    public void clear(){
        Gdx.app.debug("SelectionState", "Clear selected");
        container = null;
        info = null;
    }

    public boolean isEmpty(){
        return container == null ||
            info == null;
    }

    public boolean hasContainer() {
        return container != null;
    }
    public boolean hasInfo() {
        return info != null;
    }
}
