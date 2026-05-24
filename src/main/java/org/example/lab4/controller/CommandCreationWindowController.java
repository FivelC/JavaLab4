package org.example.lab4.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import org.example.lab4.model.*;

import java.io.IOException;

public class CommandCreationWindowController {
    InstructionTemplateModel m = InstructionTemplateModel.getInstance();
    ToolsBarModel toolsBarModel = ToolsBarModel.getInstance();
    @FXML
    private void addCommand (MouseEvent event) throws IOException {
        Button btn = (Button) event.getSource();
        AnchorPane pane = (AnchorPane) btn.getParent();
        CommandLine commandLine = new CommandLine(((ComboBox) pane.getChildren().get(0)).getValue().toString(),
                ((TextField) pane.getChildren().get(1)).getText(), ((TextField) pane.getChildren().get(2)).getText());
        m.addCommandLine(commandLine);
        toolsBarModel.update();
    }
}