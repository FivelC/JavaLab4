package org.example.lab4.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import org.example.lab4.model.IObserver;
import org.example.lab4.model.Main;
import org.example.lab4.model.Ram;
import org.example.lab4.model.ToolsBarModel;

public class MemoryValueController implements IObserver {
    private Ram ram = Main.getMemory();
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
        int size = ram.getGlobalSize();
        ScrollPane scrollPane = (ScrollPane) vboxMain.getChildren().get(1);
        GridPane gridPane = (GridPane) scrollPane.getContent();
        gridPane.getChildren().clear();
        int col = 0;
        int row = 0;
        for (int i = 0; i < size; i++, col++) {
            if (col == 5) {
                col = 0;
                row++;
            }
            Label label = new Label((i + 1) + ":" + ram.getValue(i + 1));
            gridPane.add(label, col, row);
        }


    }
}
