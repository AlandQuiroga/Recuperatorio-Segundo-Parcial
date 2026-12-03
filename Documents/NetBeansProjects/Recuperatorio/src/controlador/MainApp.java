package controlador;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("vista_atracciones.fxml"));
        Scene scene = new Scene(root, 750, 550);
        stage.setTitle("Sistema de Gestión de un Parque de Diversiones");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}