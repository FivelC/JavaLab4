module org.example.examplejavafx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires javafx.graphics;

    opens org.example.lab4.controller to javafx.fxml;
    opens org.example.lab4.model to javafx.fxml;

    exports org.example.lab4.model;
    exports org.example.lab4.controller;
}