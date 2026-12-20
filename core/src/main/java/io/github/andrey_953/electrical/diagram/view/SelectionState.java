package io.github.andrey_953.electrical.diagram.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Array;
import io.github.andrey_953.electrical.diagram.diagram.Diagram;
import io.github.andrey_953.electrical.electrical.element.ElementInfo;
import lombok.Getter;

public class SelectionState {
    @Getter private Array<Diagram.ElementContainer> elements = new Array<>();
    @Getter private ElementInfo info;

    public void selectElement(Diagram.ElementContainer element){
        if (element == null){
            Gdx.app.debug("SelectionState", "Select element clear");
            clear();
            return;
        }
        Gdx.app.debug("SelectionState", "Select element: "+element.info.getName());
        clear();
        this.elements.add(element);
    }

    public void selectElements(Array<Diagram.ElementContainer> elements){
        Gdx.app.debug("SelectionState", "Select "+elements.size+" elements");
        clear();
        this.elements.addAll(elements);
    }

    public void info(ElementInfo info){
        Gdx.app.debug("SelectionState", "Select info: "+info.getName());
        clear();
        this.info = info;
    }

    public void clear(){
        Gdx.app.debug("SelectionState", "Clear selected");
        elements.clear();
        info = null;
    }

    public boolean isEmpty(){
        return elements.isEmpty() &&
            info == null;
    }

    public boolean hasElements() {
        return !elements.isEmpty();
    }
    public boolean isSelected(Diagram.ElementContainer element){
        return elements.contains(element, true);
    }
    public boolean hasInfo() {
        return info != null;
    }
}
