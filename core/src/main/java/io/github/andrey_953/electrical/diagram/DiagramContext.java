package io.github.andrey_953.electrical.diagram;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import io.github.andrey_953.electrical.ElectricalNetwork;
import io.github.andrey_953.electrical.diagram.view.ElementsLocation;
import io.github.andrey_953.electrical.diagram.view.SelectionState;

public class DiagramContext {
    public ElectricalNetwork network;
    public ElementsLocation location;
    public Skin skin;
    public SelectionState selection;
    public OrthographicCamera camera;
}
