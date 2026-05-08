package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        TextField direccion = new TextField();
        direccion.setPromptText("Introduce tu direccion");

        Button button1 = new Button("Confirmar");

        Label label = new Label();

        button1.setOnAction(e -> {
            String Direccion = direccion.getText();
            label.setText("Direccion confirmada: " + Direccion);
        });
        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(direccion, button1, label);
        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setTitle("Formulario Direccion");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
