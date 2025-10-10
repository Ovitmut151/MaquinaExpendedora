package com.example.maquinaexpendedora;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Maquina Expendedora Ogi");
        stage.setScene(scene);
        stage.show();

        stage.setMinHeight(620);
        stage.setMinWidth(620);
        stage.setMaxHeight(800);
        stage.setMaxWidth(800);
    }
}
