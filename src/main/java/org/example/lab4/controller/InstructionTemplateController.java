package org.example.lab4.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import org.example.lab4.model.InstructionTemplateModel;
import org.example.lab4.model.ToolsBarModel;

public class InstructionTemplateController {
    InstructionTemplateModel m = InstructionTemplateModel.getInstance();
    ToolsBarModel toolsBarModel = ToolsBarModel.getInstance();



    @FXML
    void up(MouseEvent mouseEvent){
        Button btn = (Button) mouseEvent.getSource();
        AnchorPane pane = (AnchorPane) btn.getParent();
        VBox vBox = (VBox) pane.getParent();
        if (vBox.getChildren().indexOf(pane) == 0){
            return;
        }
        int indexMovable = vBox.getChildren().indexOf(pane);
        AnchorPane tmpPane = (AnchorPane) vBox.getChildren().get(indexMovable);
        vBox.getChildren().remove(indexMovable);
        vBox.getChildren().add(indexMovable-1, tmpPane);
        m.moveUpCommandLine(indexMovable);
        toolsBarModel.update();
    }

    @FXML
    void down(MouseEvent mouseEvent){
        Button btn = (Button) mouseEvent.getSource();
        AnchorPane pane = (AnchorPane) btn.getParent();
        VBox vBox = (VBox) pane.getParent();
        if (vBox.getChildren().indexOf(pane) == vBox.getChildren().size()-1){
            return;
        }
        int indexMovable = vBox.getChildren().indexOf(pane);
        AnchorPane tmpPane = (AnchorPane) vBox.getChildren().get(indexMovable);
        vBox.getChildren().remove(indexMovable);
        vBox.getChildren().add(indexMovable+1, tmpPane);
        m.moveDownCommandLine(indexMovable);
        toolsBarModel.update();
    }

    @FXML
    private void remove(MouseEvent mouseEvent){
        Button btn = (Button) mouseEvent.getSource();
        AnchorPane pane = (AnchorPane) btn.getParent();
        VBox vBox = (VBox) pane.getParent();
        m.removeCommandLine(vBox.getChildren().indexOf(pane));
        toolsBarModel.update();
    }
}
