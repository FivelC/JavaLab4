package org.example.lab4.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.lab4.model.*;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class ToolsBarController implements IObserver {

    Stage primaryStage = Main.getPrimaryStage();
    private ToolsBarModel m = ToolsBarModel.getInstance();
    private Executor executor = Main.getExecutor();

    @FXML
    public AnchorPane anchorPaneMain;

    @FXML
    void initialize()
    {
        m.addListener(this);
    }

    @FXML
    private void openAddWindow(MouseEvent event) throws IOException {
        AnchorPane commandCreationWindow = FXMLLoader.load(ToolsBarController.class.getResource("/org/example/lab4/CommandCreationWindow.fxml"));
        ComboBox comboBoxCommands = (ComboBox) commandCreationWindow.getChildren().get(0);

        comboBoxCommands.getItems().addAll(Arrays.stream(Instruction.values())
                .map(Instruction::toString)
                .toArray(String[]::new));

        Stage stage = new Stage();
        stage.setScene(new Scene(commandCreationWindow));
        stage.setTitle("Добавление команды");
        stage.setResizable(false);
        stage.initOwner(primaryStage);
        stage.initModality(Modality.WINDOW_MODAL);
        stage.showAndWait();
    }

    @FXML
    public void executeProgram(MouseEvent event) {
        Main.executeProgram();
        m.update();
    }

    public void execNext(MouseEvent event) {
        Main.execNext();
        m.update();
    }

    public void resetProgram(MouseEvent event) {
        Main.resetProgram();
        m.update();
    }

    @Override
    public void event() {
        int nextProgram = executor.getNext();
        VBox vBox = (VBox) anchorPaneMain.getParent();
        if (vBox != null) {
            ScrollPane scrollPane = (ScrollPane) vBox.getChildren().get(1);
            VBox vBox1 = (VBox) scrollPane.getContent();
            if (!vBox1.getChildren().isEmpty()) {
                if (nextProgram != 0) {
                    AnchorPane anchorPaneRed = (AnchorPane) vBox1.getChildren().get(nextProgram - 1);
                    if (nextProgram != 1) {
                        AnchorPane anchorPaneBlack = (AnchorPane) vBox1.getChildren().get(nextProgram - 2);
                        for (int i = 0; i < 3; i++) {
                            ((Label) anchorPaneBlack.getChildren().get(i)).setStyle("-fx-text-fill: black;");
                        }
                    }
                    for (int i = 0; i < 3; i++) {
                        ((Label) anchorPaneRed.getChildren().get(i)).setStyle("-fx-text-fill: red;");
                    }
                } else {
                    for (int i = 0; i < vBox1.getChildren().size(); i++) {
                        AnchorPane anchorPane = (AnchorPane) vBox1.getChildren().get(i);
                        for (int j = 0; j < 3; j++) {
                            ((Label) anchorPane.getChildren().get(j)).setStyle("-fx-text-fill: black;");
                        }
                    }
                }
            }
        }
    }
}
