package io.github.andrey_953.electrical;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import io.github.andrey_953.electrical.data.GlobalContext;
import io.github.andrey_953.electrical.diagram.DiagramScreen;

public class Drop extends Game {
    public static GlobalContext context;

    @Override
    public void create() {
        context = new GlobalContext();
        context.assets = new AssetManager();
        context.skin = new Skin(Gdx.files.internal("uiSkin.json"));
        setScreen(new DiagramScreen());
    }

    @Override
    public void dispose() {
        super.dispose();
        context.assets.dispose();
    }
}
