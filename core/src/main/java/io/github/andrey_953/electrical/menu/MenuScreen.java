package io.github.andrey_953.electrical.menu;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import io.github.andrey_953.electrical.Drop;
import io.github.andrey_953.electrical.diagram.DiagramScreen;
import io.github.andrey_953.electrical.menu.ui.PacketsPanel;
import io.github.andrey_953.electrical.menu.ui.ServicesPanel;

public class MenuScreen implements Screen {
    private final Stage stage;

    public MenuScreen() {
        this.stage = new Stage(new ExtendViewport(750,500));
//        stage.setDebugAll(true);

        Table main = new Table();
        main.add(new PacketsPanel()).grow().uniformX().pad(5);
        main.add(new ServicesPanel()).grow().uniformX().pad(5);
        main.setFillParent(true);

        TextButton button = new TextButton("Start", Drop.context.skin);
        button.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Drop.context.screen.setScreen(new DiagramScreen());
            }
        });
        main.row();
        main.add(button).colspan(2).growX();

        stage.addActor(main);
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);

        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        stage.dispose();
    }
}
