package com.example.calculadoradetemperaturafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CalculadoraTempApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(CalculadoraTempApplication.class.getResource("CalculadoraDeTemps-RyanLucas.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 364, 390);
        stage.setTitle("Calculadora de Temperaturas");
        stage.setScene(scene);
        stage.show();
    }
}
