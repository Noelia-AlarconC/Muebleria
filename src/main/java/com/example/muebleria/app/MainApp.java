package com.example.muebleria.app;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) {
        AppNavigator.setStage(stage);
        AppNavigator.showView("main-view.fxml", "Muebleria - Espacio Deco");
    }
    public static void main(String[] args) {
        launch(args);
    }
}
