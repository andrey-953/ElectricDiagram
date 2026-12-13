package io.github.andrey_953.electrical.diagram.view;

import io.github.andrey_953.electrical.diagram.Diagram;
import io.github.andrey_953.electrical.electrical.element.ElementInfo;
import lombok.Getter;

public class SelectionState {
    @Getter private Diagram.ElementContainer container;
    @Getter private ElementInfo info;

    public void selectElement(Diagram.ElementContainer container){
//        clear();
        this.container = container;
    }

    public void info(ElementInfo info){
//        clear();
        this.info = info;
    }

    public void clear(){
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
