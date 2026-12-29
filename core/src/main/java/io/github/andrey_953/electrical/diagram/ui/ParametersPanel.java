package io.github.andrey_953.electrical.diagram.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import io.avaje.spi.ServiceProvider;
import io.github.andrey_953.electrical.diagram.diagram.Diagram;
import io.github.andrey_953.electrical.diagram.diagram.DiagramContext;
import io.github.andrey_953.electrical.diagram.service.Service;
import io.github.andrey_953.electrical.diagram.view.SelectionState;
import io.github.andrey_953.electrical.electrical.element.Parameter;

import java.util.List;

@ServiceProvider(Service.class)
public class ParametersPanel extends Table implements Service {
    private SelectionState state;
    private Table parameters;
    private Label name, voltage, ampere;

    @Override
    public void init(DiagramContext context) {
        context.ui.addDockPanel("Parameters", this);

        setSkin(context.skin);
        this.state = context.selection;

        name    = new Label(null, context.skin);
        voltage = new Label(null, context.skin);
        ampere  = new Label(null, context.skin);
        parameters = new Table(context.skin);

        add(name).expandX().center().pad(5).row();
        add(voltage).expandX().center().padBottom(6).row();
        add(ampere).expandX().center().padBottom(10).row();
        add(parameters).expandX().center().row();
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        updateInformation();
    }
    private Diagram.ElementContainer prevElement;

    public void updateInformation(){
        if (state.hasElements()) {
            Diagram.ElementContainer element = state.getElements().first();

            double u = element.element.getVoltage();
            name.setText(element.info.getName());
            voltage.setText(String.format("Voltage: %.4f V", u));
            ampere.setText(String.format("Ampere: %.4f A", element.element.getAmpere()));

            if (prevElement != element){
                List<Parameter> parameters = element.element.getParameters();
                this.parameters.clear();
                for (Parameter parameter: parameters){
                    addParameter(parameter);
                }
            }

            prevElement = element;
        }else{
            name.setText("Nothing selected");
            voltage.setText(null);
            ampere.setText(null);
            prevElement = null;
            parameters.clear();
        }
    }

    public void addParameter(Parameter parameter){
        Label label = new Label(parameter.label, getSkin());
        TextField field = new TextField(
            String.valueOf(parameter.getter.get()),
            getSkin()
        );
        field.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                String input = field.getText();
                if (input == null) throw new IllegalArgumentException("null");

                String s = input.trim()
                    .replace('\u00A0', ' ')
                    .replaceAll("\\s+", "")
                    .replace(',', '.');

                s = s.replaceAll("[^0-9+\\-.eE]", "");

                if (s.isEmpty()) {
                    field.setText(
                        String.valueOf(parameter.getter.get())
                    );
                    return;
                }
                try {
                    parameter.setter.accept(Double.parseDouble(input));
                    field.setText(input);
                }catch (RuntimeException e){
                    Gdx.app.error("ParametersPanel", "Fail parse "+parameter.label+": "+input);
                    field.setText(
                        String.valueOf(parameter.getter.get())
                    );
                }
            }
        });


        parameters.add(label).pad(5);
        parameters.add(field).growX().pad(5).row();
    }
}
