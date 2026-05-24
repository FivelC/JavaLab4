package org.example.lab4.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import org.example.lab4.model.*;

import java.io.IOException;

public class CommandsPanelController implements IObserver {
    private InstructionTemplateModel m = InstructionTemplateModel.getInstance();

    @FXML
    private ScrollPane commandsPanelPane;

    @FXML
    void initialize()
    {
        m.addListener(this);
    }

    @Override
    public void event() {
        VBox box = (VBox) commandsPanelPane.getContent();
        box.getChildren().clear();
        for (CommandLine line : m.getCommandLines()) {
            AnchorPane pane = null;
            try {
                pane = FXMLLoader.load(CommandsPanelController.class.getResource("/org/example/lab4/InstructionTemplate.fxml"));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            ((Label) pane.getChildren().get(0)).setText(line.getInstruction().toString());
            ((Label) pane.getChildren().get(1)).setText(line.getArgs()[0]);
            if (line.getArgs().length > 1) {
                ((Label) pane.getChildren().get(2)).setText(line.getArgs()[1]);
            }
            box.getChildren().add(pane);
        }
    }
}
