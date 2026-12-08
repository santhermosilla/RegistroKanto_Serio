package cl.duocuc.registrokanto.app;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        AppNavigator.setStage(primaryStage);
        AppNavigator.cambiarVista("vista-principal.fxml", "Bienvenido a Registro Kanto!");
    }

    public static void main(String[] args){
        launch(args);
    }
}
