package io.github.andrey_953.electrical.diagram.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.FloatArray;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;


public class DockPanels extends WidgetGroup {
    private static final float DEFAULT_HANDLE_SIZE = 6f;

    private final Array<Table> panels = new Array<>();

    private final FloatArray handlePositions = new FloatArray();
    private final Array<Handle> handleActors = new Array<>();

    private final DiagramContext context;
    private float handleSize = DEFAULT_HANDLE_SIZE;

    private final Drawable background;

    public DockPanels(DiagramContext context) {
        this.context = context;
        background = context.skin.getDrawable("background");
        setTransform(false);
    }

    public void setHandleSize(float handleSize) {
        this.handleSize = handleSize;
        invalidate();
    }

    @Override
    public void layout() {
        if (panels.size == 0) return;

        float totalWidth = getWidth();
        float totalHeight = getHeight();
        float availableSpace = totalHeight - (panels.size - 1) * handleSize;
        if (availableSpace < 0) availableSpace = 0;

        float posFromTop = 0;
        for (int i = 0; i < panels.size; i++) {
            float startFraction = (i == 0) ? 0f : handlePositions.get(i - 1);
            float endFraction = (i == panels.size - 1) ? 1f : handlePositions.get(i);
            float size = (endFraction - startFraction) * availableSpace;

            Table panel = panels.get(i);
            panel.setBounds(0, totalHeight - posFromTop - size, totalWidth, size);
            posFromTop += size;

            if (i < panels.size - 1) {
                Handle handle = handleActors.get(i);
                handle.setBounds(0, totalHeight - posFromTop - handleSize, totalWidth, handleSize);
                posFromTop += handleSize;
            }
        }
    }

    @Override
    protected void childrenChanged() {
        invalidate();
    }

    public void addPanel(String name, Actor actor) {
        Table table = new Table(context.skin);
        table.setBackground(background);

        Table titleBar = new Table(context.skin);
        titleBar.setTouchable(Touchable.enabled);
        Label titleLabel = new Label(name, context.skin);
        titleLabel.setTouchable(Touchable.disabled);
        titleBar.add(titleLabel).growX().center();
        table.add(titleBar).growX().row();

        ScrollPane main = new ScrollPane(actor, context.skin);
        table.add(main).grow().center();

        int panelIndex = panels.size;
        panels.add(table);
        addActor(table);

        if (panels.size > 1) {
            // Перемасштабируем существующие разделители, чтобы новая панель получила 1/N.
            int newCount = panels.size;
            float scale = (newCount - 1) / (float) newCount;
            for (int i = 0; i < handlePositions.size; i++) {
                handlePositions.set(i, handlePositions.get(i) * scale);
            }
            handlePositions.add(scale);

            Handle handle = new Handle(handlePositions.size - 1);
            handleActors.add(handle);
            addActor(handle);
        }

        attachTitleDrag(titleBar, panelIndex);
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        if (background != null){
            background.draw(
                batch,
                getX(),
                getY(),
                getWidth(),
                getHeight()
            );
        }
        super.draw(batch, parentAlpha);
    }

    private float getPanelMinHeight(int panelIndex) {
        Table panel = panels.get(panelIndex);
        return panel.getMinHeight();
    }

    private void attachTitleDrag(Actor title, int panelIndex) {
        title.addListener(new InputListener() {
            private float startFraction;
            private float startStageY;
            private int handleIndex = -1;
            private boolean dragging;

            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (pointer != 0 || button != 0) return false;
                if (panelIndex < handlePositions.size) {
                    handleIndex = panelIndex;
                } else if (panelIndex - 1 >= 0 && panelIndex - 1 < handlePositions.size) {
                    handleIndex = panelIndex - 1;
                } else {
                    return false;
                }
                dragging = true;
                startFraction = handlePositions.get(handleIndex);
                startStageY = event.getStageY();
                event.handle();
                return true;
            }

            @Override
            public void touchDragged(InputEvent event, float x, float y, int pointer) {
                if (!dragging) return;
                applyDrag(handleIndex, startFraction, startStageY, event.getStageY());
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                dragging = false;
            }
        });
    }

    private void applyDrag(int handleIndex, float startFraction, float startStageY, float currentStageY) {
        float totalHeight = getHeight();
        float availableSpace = totalHeight - (panels.size - 1) * handleSize;
        if (availableSpace <= 0) return;


        float delta = startStageY - currentStageY;
        float newFraction = startFraction + delta / availableSpace;


        float prevMinFraction = getPanelMinHeight(handleIndex) / availableSpace;
        float nextMinFraction = getPanelMinHeight(handleIndex + 1) / availableSpace;

        float prevFraction = (handleIndex == 0) ? 0f : handlePositions.get(handleIndex - 1);
        float nextFraction = (handleIndex == handlePositions.size - 1) ? 1f : handlePositions.get(handleIndex + 1);

        float minValue = prevFraction + prevMinFraction;
        float maxValue = nextFraction - nextMinFraction;
        if (minValue > maxValue) return;

        newFraction = Math.max(minValue, Math.min(maxValue, newFraction));
        handlePositions.set(handleIndex, newFraction);
        invalidate();
    }

    private class Handle extends Actor {
        private final int index;
        private float startStageY;
        private float startFraction;
        private boolean dragging;
        private final Drawable drawable;

        Handle(int index) {
            this.index = index;
            setTouchable(Touchable.enabled);
            drawable = context.skin.getDrawable("handle");
            addListener(new InputListener() {
                @Override
                public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                    if (dragging) return false;
                    if (pointer != 0 || button != 0) return false;
                    dragging = true;
                    startStageY = event.getStageY();
                    startFraction = handlePositions.get(Handle.this.index);
                    event.handle();
                    return true;
                }

                @Override
                public void touchDragged(InputEvent event, float x, float y, int pointer) {
                    if (!dragging) return;
                    applyDrag(Handle.this.index, startFraction, startStageY, event.getStageY());
                }

                @Override
                public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                    dragging = false;
                }
            });
        }

        @Override
        public void draw(Batch batch, float parentAlpha) {
            if (drawable == null) return;
            Color c = getColor();
            batch.setColor(c.r, c.g, c.b, c.a * parentAlpha);
            drawable.draw(batch, getX(), getY(), getWidth(), getHeight());
        }
    }
}
