package io.github.andrey_953.electrical;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import io.github.andrey_953.electrical.data.GlobalContext;
import io.github.andrey_953.electrical.data.ExtensionBase;
import io.github.andrey_953.electrical.diagram.DiagramScreen;
import io.github.andrey_953.electrical.mod.Extension;

public class Drop extends Game {
    public static GlobalContext context;

    @Override
    public void create() {
        context = new GlobalContext();
        context.assets = new AssetManager();
        context.skin = new Skin(Gdx.files.internal("uiSkin.json"));
        context.packets = new ExtensionBase();

        FileHandle packets = Gdx.files.local("packets/");
        if (!packets.exists()){
            packets.mkdirs();
        }
        FileHandle[] files= packets.list();

        PacketsLoader loader = new PacketsLoader();
        for (FileHandle handle: files){
            try {
                Extension extension = loader.load(handle);
                context.packets.addPacket(extension);
            }catch (RuntimeException e){
                Gdx.app.error("Drop", e.getMessage());
            }
        }

        setScreen(new DiagramScreen());
    }

    @Override
    public void dispose() {
        super.dispose();
        context.assets.dispose();
    }
}
