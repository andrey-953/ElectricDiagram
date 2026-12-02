package io.github.andrey_953.electrical.diagram.view;

import io.github.andrey_953.electrical.element.Element;
import io.github.andrey_953.electrical.element.Point;
import lombok.Getter;

public class SelectionState {
    @Getter private Point point;
    @Getter private Element element;

    public void selectPoint(Point p)     { this.point = p; this.element = null; }
    public void selectElement(Element e) { this.element = e; this.point = null; }

    public void clear() { point = null; element = null; }

    public boolean hasPoint()   { return point != null; }
    public boolean hasElement() { return element != null; }
    public boolean isEmpty()    { return point == null && element == null; }
}
