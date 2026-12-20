package io.github.andrey_953.electrical.diagram.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;

import com.badlogic.gdx.utils.Array;
import io.github.andrey_953.electrical.diagram.diagram.Diagram;
import io.github.andrey_953.electrical.electrical.element.Point;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;

public class CircuitRenderer {
    private static final float GRID_SIZE = 150;
    private static final float POINT_R = 4f;
    public static final Color BG = new Color(0.10f, 0.11f, 0.13f, 1f);
    public static final Color GC = new Color(0.15f, 0.16f, 0.18f, 1f);

    private final ShapeRenderer shapes = new ShapeRenderer();
    private final SpriteBatch batch = new SpriteBatch();
    private final BitmapFont font = new BitmapFont();

    private final OrthographicCamera camera;
    private final SelectionState selection;

    private final Diagram diagram;

    private final Array<RenderService> services = new Array<>();

    public CircuitRenderer(DiagramContext context) {
        this.camera = context.camera;
        this.diagram = context.diagram;
        this.selection = context.selection;
        font.getData().setScale(1.0f);
    }

    public void draw() {
        Gdx.gl.glClearColor(BG.r, BG.g, BG.b, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        Gdx.gl.glEnable(GL20.GL_BLEND);
        camera.update();

        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        drawGrid();

        for (Diagram.ElementContainer e : diagram.getElements()) drawElement(e);
        for (Point p : diagram.getPoints())     drawPoint(p);

        for (RenderService service: services){
            service.draw(shapes);
        }

        shapes.end();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        drawLabels();
        batch.end();
    }

    private void drawGrid() {
        float halfW = camera.viewportWidth  * 0.5f * camera.zoom;
        float halfH = camera.viewportHeight * 0.5f * camera.zoom;

        float cx = camera.position.x;
        float cy = camera.position.y;

        int left   = (int) Math.floor((cx - halfW) / GRID_SIZE);
        int right  = (int) Math.ceil ((cx + halfW) / GRID_SIZE);
        int bottom = (int) Math.floor((cy - halfH) / GRID_SIZE);
        int top    = (int) Math.ceil ((cy + halfH) / GRID_SIZE);

        shapes.setColor(GC);
        for (int col = left; col <= right; ++col) {
            float x = col * GRID_SIZE;
            shapes.rectLine(x, bottom * GRID_SIZE, x, top * GRID_SIZE, 3);
        }

        for (int row = bottom; row <= top; ++row) {
            float y = row * GRID_SIZE;
            shapes.rectLine(left * GRID_SIZE, y, right * GRID_SIZE, y, 3);
        }
    }

    private void drawPoint(Point p) {
        Vector2 v = diagram.getPosition(p);
        if (v == null) return;
        double t = Math.max(-1f, Math.min(1f, p.getPotential() / 10f));

        shapes.setColor((float) (0.5 + 0.5 * t), 0.25f, (float) (0.5 - 0.5 * t), 1f);
        shapes.circle(v.x, v.y, POINT_R, 20);

        if (p.isFixed()) {
            shapes.setColor(0.3f, 1f, 0.3f, 1f);
            shapes.circle(v.x, v.y, POINT_R * 0.5f, 16);
        }
    }

    private void drawElement(Diagram.ElementContainer e) {
        Vector2 a = e.getInput();
        Vector2 b = e.getOutput();

        if (selection.hasElements()){
            if (selection.isSelected(e)) {
                shapes.setColor(1f, 1f, 0f, 0.7f);
                shapes.rectLine(a.x, a.y, b.x, b.y, 6f);
            }
        }
        shapes.setColor(Color.WHITE);
        e.drawable.draw(
            shapes,
            a, b
        );
    }

    private void drawLabels() {
        for (Point p : diagram.getPoints()) {
            Vector2 v = diagram.getPosition(p);
            if (v == null) continue;
            font.setColor(p.isFixed() ? new Color(0.5f, 1f, 0.5f, 1f) : Color.WHITE);
            font.draw(batch, String.format("%.2f V", p.getPotential()), v.x + 14, v.y + 26);
        }
        font.setColor(0.85f, 0.85f, 0.9f, 1f);
        for (Diagram.ElementContainer container : diagram.getElements()) {
            Vector2 a = container.getInput();
            Vector2 b = container.getOutput();
            if (a == null || b == null) continue;
            font.draw(batch, container.info.getName(),
                    (a.x + b.x) / 2f + 8f, (a.y + b.y) / 2f + 4f);
        }
    }

    public void addRender(RenderService render){
        services.add(render);
    }

    public void dispose() {
        shapes.dispose();
        batch.dispose();
        font.dispose();
    }
}
