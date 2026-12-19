package io.github.andrey_953.electrical.electrical;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.DefaultPool;
import com.badlogic.gdx.utils.Pool;
import io.github.andrey_953.electrical.electrical.element.Element;
import io.github.andrey_953.electrical.electrical.element.Point;
import io.github.andrey_953.electrical.electrical.event.ChangeDiagramEvent;

import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;

public class DiagramGraph {
    private final ElectricalNetwork network;
    private final Map<Point, Point> parent = new IdentityHashMap<>();
    private final Set<Point> connections = new HashSet<>();
    private final Pool<ChangeDiagramEvent> eventPool = new DefaultPool<>(ChangeDiagramEvent::new);
    private boolean refreshing = false;

    public DiagramGraph(ElectricalNetwork network) {
        this.network = network;
    }

    public void refresh() {
        if (refreshing) return;
        Gdx.app.debug("DiagramGraph", "Refresh diagram graph");
        refreshing = true;

        ChangeDiagramEvent event = eventPool.obtain();
        network.getEventSystem().fire(event);
        eventPool.free(event);

        try {
            rebuild();
            ensureGrounds();
            clearSinglesPoints();
        }finally {
            refreshing = false;
        }
    }

    private Point getRoot(Point point) {
        if (!parent.containsKey(point)) return point;
        return find(point);
    }

    private Point find(Point p) {
        Point root = p;
        while (true) {
            Point par = parent.get(root);
            if (par == null || par == root) break;
            root = par;
        }
        Point cur = p;
        while (cur != root) {
            Point next = parent.get(cur);
            parent.put(cur, root);
            cur = next;
        }
        return root;
    }

    private void union(Point a, Point b) {
        Point ra = find(a), rb = find(b);
        if (ra != rb) parent.put(rb, ra);
    }

    private void rebuild() {
        parent.clear();
        for (Element e : network.getElements()) {
            Point a = e.getInput(), b = e.getOutput();
            if (a == null || b == null) continue;
            if (!parent.containsKey(a)) parent.put(a, a);
            if (!parent.containsKey(b)) parent.put(b, b);
            union(a, b);
        }
    }

    private void ensureGrounds() {
        for (Point point : network.getPoints()) {
            point.unfixed();
            getRoot(point).fixAt(0);
        }
    }

    private void clearSinglesPoints(){
        connections.clear();

        for (Element element: network.getElements()){
            connections.add(element.getInput());
            connections.add(element.getOutput());
        }

        Array<Point> removeList = new Array<>();
        for (Point point: network.getPoints()){
            if (!connections.contains(point)){
                removeList.add(point);
            }
        }
        if (removeList.isEmpty()){
            return;
        }
        Gdx.app.debug("DiagramGraph", "Remove "+removeList.size +" singles points");
        for (Point point: removeList){
            network.removePoint(point);
        }
    }

    public Array<Element> searchConnectionElement(Point point){
        Gdx.app.debug("DiagramGraph", "Searching for connection elements");
        Array<Element> res = new Array<>();
        for (Element element: network.getElements()){
            if (element.getOutput() == point){
                res.add(element);
            }
            if (element.getInput() == point){
                res.add(element);
            }
        }
        return res;
    }
}
