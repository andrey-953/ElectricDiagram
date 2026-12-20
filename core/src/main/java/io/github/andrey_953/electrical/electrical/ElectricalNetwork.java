package io.github.andrey_953.electrical.electrical;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.DefaultPool;
import com.badlogic.gdx.utils.Pool;
import io.github.andrey_953.electrical.electrical.element.Element;
import io.github.andrey_953.electrical.electrical.element.Point;
import io.github.andrey_953.electrical.electrical.event.DiagramEventSystem;
import lombok.Getter;
import lombok.Setter;

public class ElectricalNetwork {
    @Getter @Setter private float eps = 0.4f;
    @Getter private final Array<Point> points = new Array<>();
    @Getter private final Array<Element> elements = new Array<>();
    @Getter private final DiagramEventSystem eventSystem = new DiagramEventSystem();
    private final DiagramGraph graph = new DiagramGraph(this);
    private final Pool<Point> pool = new DefaultPool<>(() -> new Point(graph::refresh));

    public Point createPoint() {
        Point point = pool.obtain();
        points.add(point);
        return point;
    }
    public void addElement(Element e) {
        elements.add(e);
        graph.refresh();
    }

    public void removeElement(Element element) {
        Gdx.app.debug("DiagramGraph", "Remove element");
        elements.removeValue(element, true);
        graph.refresh();
    }

    public void removeElementAll(Iterable<Element> elements) {
        Gdx.app.debug("DiagramGraph", "Remove element");
        for (Element element: elements){
            this.elements.removeValue(element, true);
        }
        graph.refresh();
    }

    public void removePoint(Point point) {
        Gdx.app.debug("DiagramGraph", "Remove point");
        points.removeValue(point, true);
        pool.free(point);
        for (Element element: graph.searchConnectionElement(point)){
            removeElement(element);
        }
        graph.refresh();
    }

    public void clear() {
        points.clear();
        elements.clear();
    }

    public void update() {
        for (Point p : points) p.reset();
        for (Element e : elements) e.calculate();
        for (Point p : points) p.update(eps);
    }
}
