package org.example;

// Importación de clases necesarias de JavaFX
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Clase Optional para manejar resultados opcionales
import java.util.Optional;

// Clase principal que hereda de Application
public class Main extends Application {

    // Método que inicia la interfaz gráfica
    @Override
    public void start(Stage primaryStage) {

        // Crear botón
        Button boton =
                new Button("Ingresar texto");

        // Evento del botón:
        // llama al método abrirDialogo()
        boton.setOnAction(
                e -> abrirDialogo()
        );

        // Crear VBox con separación de 20 píxeles
        VBox root = new VBox(20);

        // Añadir botón al contenedor
        root.getChildren().add(boton);

        // Crear escena
        Scene scene =
                new Scene(root, 300, 200);

        // Configurar ventana principal
        primaryStage.setTitle(
                "Diálogo de entrada"
        );

        // Asignar escena
        primaryStage.setScene(scene);

        // Mostrar ventana
        primaryStage.show();
    }

    // Método privado encargado de abrir
    // una ventana de entrada de texto
    private void abrirDialogo() {

        // Crear diálogo para introducir texto
        TextInputDialog dialogo =
                new TextInputDialog();

        // Configurar título
        dialogo.setTitle(
                "Entrada de texto"
        );

        // Configurar encabezado
        dialogo.setHeaderText(
                "Introduce un texto"
        );

        // Texto descriptivo del campo
        dialogo.setContentText(
                "Escribe aquí:"
        );

        // Mostrar ventana y obtener resultado
        Optional<String> resultado =
                dialogo.showAndWait();

        // Si el usuario escribió algo y pulsó aceptar,
        // se imprime el texto en consola
        resultado.ifPresent(texto ->
                System.out.println(
                        "Texto ingresado: " + texto
                )
        );
    }

    // Método principal que inicia aplicación
    public static void main(String[] args) {
        launch(args);
    }
}
