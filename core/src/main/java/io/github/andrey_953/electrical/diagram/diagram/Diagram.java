package io.github.andrey_953.electrical.diagram.diagram;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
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
    @Getter public final DiagramSearcher searcher;
    final Array<ElementContainer> elements = new Array<>();
    final Map<Point, Vector2> pointPosition = new IdentityHashMap<>();
    final ElectricalNetwork network;
    private final ElementDrawable defaultDrawable = ShapeRenderer::line;

    public Diagram() {
        this.network = new ElectricalNetwork();
        searcher = new DiagramSearcher(this);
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

    public void remove(ElementContainer elementContainer){
        elements.removeValue(elementContainer, true);
        network.removeElement(elementContainer.element);
    }

    public void remove(Array<ElementContainer> elements){
        this.elements.removeAll(elements, true);

        network.removeElementAll(() -> new Iterator<>() {
            private final Iterator<ElementContainer> iterator = elements.iterator();

            @Override
            public boolean hasNext() {
                return iterator.hasNext();
            }

            @Override
            public Element next() {
                return iterator.next().element;
            }
        });
    }


    public Iterable<Point> getPoints() {
        return network.getPoints();
    }

    public Iterable<ElementContainer> getElements(){
        return elements;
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
