package io.github.andrey_953.electrical.diagram.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;

import io.github.andrey_953.electrical.ElectricalNetwork;
import io.github.andrey_953.electrical.element.Element;
import io.github.andrey_953.electrical.element.Point;
import io.github.andrey_953.electrical.diagram.DiagramContext;

public class CircuitRenderer {
    private static final float POINT_R = 10f;
    public static final Color BG = new Color(0.10f, 0.11f, 0.13f, 1f);

    private final ShapeRenderer shapes = new ShapeRenderer();
    private final SpriteBatch batch = new SpriteBatch();
    private final BitmapFont font = new BitmapFont();

    private final OrthographicCamera camera;
    private final ElectricalNetwork network;
    private final ElementsLocation location;
    private final SelectionState selection;

    public CircuitRenderer(DiagramContext context) {
        this.camera = context.camera;
        this.network = context.network;
        this.location = context.location;
        this.selection = context.selection;
        font.getData().setScale(1.0f);
    }

    public void draw() {
        Gdx.gl.glClearColor(BG.r, BG.g, BG.b, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        camera.update();

        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        for (Element e : network.getElements()) drawElement(e);
        for (Point p : network.getPoints())     drawPoint(p);
        if (location.isDragging())              drawDrag();

        shapes.end();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        drawLabels();
        batch.end();
    }

    // ------------------------------------------------------------------
    // точки
    // ------------------------------------------------------------------
    private void drawPoint(Point p) {
        Vector2 v = location.positionOf(p);
        if (v == null) return;
        double t = Math.max(-1f, Math.min(1f, p.getPotential() / 10f));

        if (p == selection.getPoint()) {
            shapes.setColor(1f, 1f, 0f, 1f);
            shapes.circle(v.x, v.y, POINT_R * 1.4f, 24);
        }

        shapes.setColor((float) (0.5 + 0.5 * t), 0.25f, (float) (0.5 - 0.5 * t), 1f);
        shapes.circle(v.x, v.y, POINT_R, 20);

        if (p.isFixed()) {
            shapes.setColor(0.3f, 1f, 0.3f, 1f);
            shapes.circle(v.x, v.y, POINT_R * 0.5f, 16);
        }
    }

    // ------------------------------------------------------------------
    // элементы
    // ------------------------------------------------------------------
    private void drawElement(Element e) {
        Vector2 a = location.positionOf(e.getInput());
        Vector2 b = location.positionOf(e.getOutput());
        if (a == null || b == null) return;

        if (e == selection.getElement()) {
            shapes.setColor(1f, 1f, 0f, 0.7f);
            shapes.rectLine(a.x, a.y, b.x, b.y, 6f);
        }
        shapes.setColor(0.65f, 0.65f, 0.7f, 1f);
        shapes.rectLine(a.x, a.y, b.x, b.y, 2f);

        if (e.getInfo() != null && e.getInfo().getDrawable() != null){
            e.getInfo().getDrawable().draw(
                shapes,
                a, b
            );
        }
    }

    // ------------------------------------------------------------------
    // drag-линия
    // ------------------------------------------------------------------
    private void drawDrag() {
        Vector2 a = location.positionOf(location.getDragFrom());
        if (a == null) return;
        shapes.setColor(1f, 1f, 0f, 0.6f);
        shapes.rectLine(a.x, a.y, location.getDragX(), location.getDragY(), 2f);
    }

    // ------------------------------------------------------------------
    // подписи
    // ------------------------------------------------------------------
    private void drawLabels() {
        for (Point p : network.getPoints()) {
            Vector2 v = location.positionOf(p);
            if (v == null) continue;
            font.setColor(p.isFixed() ? new Color(0.5f, 1f, 0.5f, 1f) : Color.WHITE);
            font.draw(batch, String.format("%.2f V", p.getPotential()), v.x + 14, v.y + 26);
        }
        font.setColor(0.85f, 0.85f, 0.9f, 1f);
        for (Element e : network.getElements()) {
            Vector2 a = location.positionOf(e.getInput());
            Vector2 b = location.positionOf(e.getOutput());
            if (a == null || b == null) continue;
            font.draw(batch, e.getInfo().getName(),
                    (a.x + b.x) / 2f + 8f, (a.y + b.y) / 2f + 4f);
        }
    }

    public void dispose() {
        shapes.dispose();
        batch.dispose();
        font.dispose();
    }
}
