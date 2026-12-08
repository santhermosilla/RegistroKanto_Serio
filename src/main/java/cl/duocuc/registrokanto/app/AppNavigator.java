package cl.duocuc.registrokanto.app;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppNavigator {

    private static Stage mainStage;

    public static void setStage(Stage stage) {
        mainStage = stage;
    }

    public static void cambiarVista(String fxml, String titulo){
        try {
            String ruta = "/cl/duocuc/registrokanto/view/" + fxml;
            FXMLLoader fxmlLoader = new FXMLLoader(AppNavigator.class.getResource(ruta));
            Parent root = fxmlLoader.load();

            mainStage.setTitle(titulo);

            if (mainStage.getScene() == null) {
                mainStage.setScene(new Scene(root,700,500));
            } else {
                mainStage.getScene().setRoot(root);
            }

            mainStage.show();
        } catch (Exception e) {
            throw new RuntimeException("Error al cargar vista", e);
        }
    }
}
