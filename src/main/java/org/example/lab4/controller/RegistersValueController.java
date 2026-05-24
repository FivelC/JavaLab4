package org.example.lab4.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.lab4.model.*;

import java.util.List;

public class RegistersValueController implements IObserver {
    private IProcessor cpu = Main.getProcessor();
    private ToolsBarModel m = ToolsBarModel.getInstance();

    @FXML
    void initialize()
    {
        m.addListener(this);
    }

    @FXML
    public VBox vboxMain;

    @Override
    public void event(){
        List<Integer> regValues =  cpu.getRegistersValues();
        HBox hbox = (HBox) vboxMain.getChildren().get(1);
        for (int i = 0; i < hbox.getChildren().size(); i++){
            ((Label) ((VBox) hbox.getChildren().get(i)).getChildren().get(1)).setText(regValues.get(i).toString());
        }
    }
}
