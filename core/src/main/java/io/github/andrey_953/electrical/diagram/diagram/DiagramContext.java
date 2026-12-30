package io.github.andrey_953.electrical.diagram.diagram;

import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.ButtonGroup;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import com.badlogic.gdx.utils.Array;
import io.github.andrey_953.electrical.diagram.ui.UI;
import io.github.andrey_953.electrical.diagram.view.CircuitRenderer;
import io.github.andrey_953.electrical.diagram.view.PlacementMode;
import io.github.andrey_953.electrical.diagram.view.SelectionState;
import io.github.andrey_953.electrical.electrical.element.ElementsPacket;

public class DiagramContext {
    public UI ui;
    public Stage stage;
    public Skin skin;
    public CircuitRenderer renderer;
    public SelectionState selection;
    public OrthographicCamera camera;
    public InputMultiplexer input;
    public Diagram diagram;
    public PlacementMode mode = PlacementMode.SELECT;
    public ButtonGroup<Button> modeGroup;
    public Array<ElementsPacket> packets;
}
