package io.github.andrey_953.electrical;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import io.github.andrey_953.electrical.data.GlobalContext;
import io.github.andrey_953.electrical.data.PacketsBase;
import io.github.andrey_953.electrical.data.ServiceBase;
import io.github.andrey_953.electrical.loaders.ExternalLoader;
import io.github.andrey_953.electrical.loaders.InternalLoader;
import io.github.andrey_953.electrical.menu.MenuScreen;

public class Drop extends Game {
    public static GlobalContext context;

    @Override
    public void create() {
        Gdx.app.setLogLevel(Application.LOG_DEBUG);

        context = new GlobalContext();
        context.assets = new AssetManager();
        context.skin = new Skin(Gdx.files.internal("uiSkin.json"));
        context.services = new ServiceBase();
        context.packets = new PacketsBase();
        context.screen = screen -> {
            Drop.this.setScreen(screen);
            return true;
        };

        FileHandle packets = Gdx.files.local("packets/");
        if (!packets.exists()){
            packets.mkdirs();
        }

        try {
            InternalLoader.load();
            ExternalLoader.load(packets.list());
        }catch (RuntimeException e){
            Gdx.app.error("Drop", "File load extension: " + e.getMessage());
        }

        setScreen(new MenuScreen());
    }

    @Override
    public void dispose() {
        super.dispose();
        context.assets.dispose();
    }
}
