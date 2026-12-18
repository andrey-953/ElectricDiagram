package io.github.andrey_953.electrical.data;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class GlobalContext {
    public PacketsBase packets;
    public ServiceBase services;
    public AssetManager assets;
    public Skin skin;
    public ScreenManger screen;

    public interface ScreenManger{
        boolean setScreen(Screen screen);
    }
}
