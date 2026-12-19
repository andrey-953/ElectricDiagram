package io.github.andrey_953.electrical.diagram;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Null;
import io.github.andrey_953.electrical.electrical.ElectricalNetwork;
import io.github.andrey_953.electrical.electrical.element.Element;
import io.github.andrey_953.electrical.electrical.element.ElementInfo;
import io.github.andrey_953.electrical.electrical.element.ElementDrawable;
import io.github.andrey_953.electrical.electrical.element.Point;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;

import java.util.*;
import java.util.function.Function;

public class Diagram {
    @Getter private final List<ElementContainer> elements = new ArrayList<>();
    private final Map<Point, Vector2> pointPosition = new IdentityHashMap<>();
    private final ElectricalNetwork network;
    private final ElementDrawable defaultDrawable = ShapeRenderer::line;

    public Diagram() {
        this.network = new ElectricalNetwork();
    }

    public ElementContainer createElement(@NonNull ElementInfo info, Point input, Point output){
        Objects.requireNonNull(info, "info must not be null");

        Element element = info.create();
        element.setInput(input);
        element.setOutput(output);
        ElementDrawable drawable = info.getDrawable();
        if (drawable == null){
            drawable = defaultDrawable;
        }
        ElementContainer elementContainer = new ElementContainer(
            element,
            info,
            drawable,
            pointPosition::get
        );
        elements.add(elementContainer);
        network.addElement(element);
        return elementContainer;
    }

    public Vector2 getPosition(Point point){
        return pointPosition.get(point);
    }

    public void update(){
        for (int i=0;i<10;++i){
            network.update();
        }
    }

    public Point createPoint(Vector2 position){
        Point point = network.createPoint();
        pointPosition.put(point, position.cpy());
        return point;
    }
    public Point createPoint(float x, float y){
        Point point = network.createPoint();
        pointPosition.put(point, new Vector2(x, y));
        return point;
    }

    public void remove(ElementContainer elementContainer){
        elements.remove(elementContainer);
        network.removeElement(elementContainer.element);
    }

    public Iterable<Point> getPoints() {
        return network.getPoints();
    }

    @Null
    public Point findPoint(Vector2 point, float dist) {
        return pointPosition.entrySet().stream()
            .filter(entry ->
                entry.getValue().dst2(point) <= dist*dist
            ).map(Map.Entry::getKey)
            .findFirst().orElse(null);
    }

    @Null
    public Point findPoint(float x, float y, float dist) {
        return pointPosition.entrySet().stream()
            .filter(entry ->
                entry.getValue().dst2(x, y) <= dist*dist
            ).map(Map.Entry::getKey)
            .findFirst().orElse(null);
    }

    @Null
    public ElementContainer findElement(Vector2 point, float dist) {
        return elements.stream()
            .filter(entry ->
                distElement(entry, point, dist)
            ).findFirst().orElse(null);
    }

    private boolean distElement(ElementContainer element, Vector2 point, float dist) {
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

    @AllArgsConstructor
    public static class ElementContainer {
        @NonNull public final Element element;
        @NonNull public final ElementInfo info;
        @NonNull public final ElementDrawable drawable;
        @NonNull private final Function<Point, Vector2> source;

        public Vector2 getInput(){
            return source.apply(element.getInput());
        }
        public Vector2 getOutput(){
            return source.apply(element.getOutput());
        }
    }
}
