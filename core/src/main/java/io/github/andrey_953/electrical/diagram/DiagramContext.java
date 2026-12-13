package io.github.andrey_953.electrical.diagram;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import io.github.andrey_953.electrical.ElectricalNetwork;
import io.github.andrey_953.electrical.diagram.view.ElementsLocation;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;
import io.github.andrey_953.electrical.diagram.view.SelectionState;

public class DiagramContext {
    public Skin skin;
    public ElectricalNetwork network;
    public ElementsLocation location;
    public SelectionState selection;
    public OrthographicCamera camera;
    public Diagram diagram;
    public PlacementMode mode = PlacementMode.SELECT;
}
