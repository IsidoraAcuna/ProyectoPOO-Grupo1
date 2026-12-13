package org.example.centroeventoslosaromos;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AppCentroDeEventos extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AppCentroDeEventos.class.getResource("/org/example/centroeventoslosaromos/visualizacion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 500);
        stage.setTitle("Centro de eventos los Aromos");
        stage.setScene(scene);
        stage.show();
    }
}
