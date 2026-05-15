package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.stage.Stage;

import java.util.Optional;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        Button boton = new Button("Ingresar texto");

        // Evento del botón
        boton.setOnAction(e -> abrirDialogo());

        VBox root = new VBox(20);
        root.getChildren().add(boton);

        Scene scene = new Scene(root, 300, 200);

        primaryStage.setTitle("Diálogo de entrada");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Método privado
    private void abrirDialogo() {

        TextInputDialog dialogo = new TextInputDialog();

        dialogo.setTitle("Entrada de texto");
        dialogo.setHeaderText("Introduce un texto");
        dialogo.setContentText("Escribe aquí:");

        // Obtener resultado
        Optional<String> resultado = dialogo.showAndWait();

        resultado.ifPresent(texto ->
                System.out.println("Texto ingresado: " + texto)
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}