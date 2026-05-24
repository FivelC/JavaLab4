package org.example.lab4.model;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    private static Stage primaryStage;
    private static Program program = new Program();
    private static Ram memory = new Ram(1024);
    private static IProcessor cpu = BProcessor.build(memory);
    private static Executor executor = new Executor(cpu);

    public static Ram getMemory() {
        return memory;
    }

    public static Executor getExecutor() {
        return executor;
    }

    @Override
    public void start(Stage stage) throws IOException  {
        primaryStage = stage;
        initStage();
    }

    private static void initStage() throws IOException {
        GridPane root = FXMLLoader.load(Main.class.getResource("/org/example/lab4/MainWindow.fxml"));

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("CPU");
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static Program getProgram() {
        return program;
    }

    public static void executeProgram() { executor.run(program); }

    public static IProcessor getProcessor() { return cpu; }

    public static void execNext() {
        executor.runNext(program);
        program.printCommandLines();
    }

    public static void resetProgram() {
        executor.reset();
        cpu.reset();
        memory.reset();
    }

    public static void main(String[] args) {
        launch();
    }


}
