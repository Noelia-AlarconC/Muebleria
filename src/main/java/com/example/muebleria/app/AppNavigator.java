package com.example.muebleria.app;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public final class AppNavigator {
    private static Stage mainStage;
    private AppNavigator() {
    }

    public static void setStage(Stage stage) {
        mainStage = stage;
        mainStage.setMinWidth(720);
        mainStage.setMinHeight(480);
    }

    public static void showView(String fxml, String title) {
        if (mainStage == null) {
            throw new IllegalStateException("La ventana principal todavía no está configurada.");
        }
        URL resource = AppNavigator.class.getResource("/com/example/muebleria/" + fxml);
        if (resource == null) {
            throw new IllegalArgumentException("No se encontró la vista: /" + fxml);
        }
        try {
            Parent root = new FXMLLoader(resource).load();
            Scene scene = new Scene(root, 1250, 700);
            mainStage.setTitle(title);
            mainStage.setScene(scene);
            mainStage.show();
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar la vista " + fxml, e);
        }
    }
}
