package io.github.andrey_953.electrical.diagram.diagram;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Null;
import io.github.andrey_953.electrical.electrical.element.Point;

import java.util.Map;

public class DiagramSearcher {
    private final Diagram diagram;

    public DiagramSearcher(Diagram diagram) {
        this.diagram = diagram;
    }

    @Null
    public Point findPoint(Vector2 point, float dist) {
        return diagram.pointPosition.entrySet().stream()
            .filter(entry ->
                entry.getValue().dst2(point) <= dist*dist
            ).map(Map.Entry::getKey)
            .findFirst().orElse(null);
    }

    @Null
    public Point findPoint(float x, float y, float dist) {
        return diagram.pointPosition.entrySet().stream()
            .filter(entry ->
                entry.getValue().dst2(x, y) <= dist*dist
            ).map(Map.Entry::getKey)
            .findFirst().orElse(null);
    }

    @Null
    public Diagram.ElementContainer findElement(Vector2 point, float dist) {
        for (Diagram.ElementContainer entry: diagram.elements) {
            if (distElement(entry, point, dist)) return entry;
        }
        return null;
    }

    private boolean distElement(Diagram.ElementContainer element, Vector2 point, float dist) {
        Vector2 dir = new Vector2(element.getInput()).sub(element.getOutput());
        float len = dir.len();

        if (len < 1e-6f) {
            return point.dst2(element.getOutput()) <= dist * dist;
        }

        Vector2 u = dir.scl(1f / len);
        Vector2 p = point.cpy().sub(element.getOutput());

        float perp = Math.abs(u.x * p.y - u.y * p.x);
        if (perp > dist) return false;

        float along = u.dot(p);
        return along >= -dist && along <= len + dist;
    }

    public Array<Diagram.ElementContainer> findElements(Rectangle rectangle){
        Array<Diagram.ElementContainer> elements = new Array<>();

        for (Diagram.ElementContainer element: diagram.elements){
            Vector2 out = element.getOutput();
            Vector2 inp = element.getInput();

            if (rectangle.contains(out)
                && rectangle.contains(inp)){
                elements.add(element);
            }
        }
        return elements;
    }
}
