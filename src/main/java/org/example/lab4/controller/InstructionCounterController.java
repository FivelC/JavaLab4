package org.example.lab4.controller;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import org.example.lab4.model.*;

import java.util.List;

public class InstructionCounterController implements IObserver {
    private Program program = Main.getProgram();
    private ToolsBarModel m = ToolsBarModel.getInstance();

    @FXML
    public VBox vboxMain;

    @FXML
    void initialize()
    {
        m.addListener(this);
    }

    @Override
    public void event() {
        List<String> list = program.getInstructionsDecendingOrder();
        ScrollPane scrollPane = (ScrollPane) vboxMain.getChildren().get(1);
        VBox vBox = (VBox) scrollPane.getContent();
        vBox.setAlignment(Pos.CENTER);
        vBox.getChildren().clear();
        for (String s : list){
            vBox.getChildren().add(new Label(s){{
                setAlignment(Pos.CENTER);
            }});
        }
    }
}
