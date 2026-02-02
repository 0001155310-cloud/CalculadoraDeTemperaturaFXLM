package com.example.calculadoradetemperaturafx;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CalculadoraTempController {

    @FXML private ComboBox<String> comboDe;
    @FXML private ComboBox<String> comboPara;

    @FXML private TextField txtfieldTempInicial;
    @FXML private TextField txtfieldTempFinal;

    @FXML
    private void initialize(){

        comboDe.getItems().addAll("Celsius (C°)", "Fahrenheit (F°)", "Kelvin (K°)");
        comboPara.getItems().addAll("Celsius (C°)", "Fahrenheit (F°)", "Kelvin (K°)");

    }

    @FXML
    private void calcular() {

        Double valor = Double.valueOf(txtfieldTempInicial.getText());
        String de = comboDe.getValue();
        String para = comboPara.getValue();

//Declarando o resultado final dependendo da temp selecionada


        //De = Celsius
        if (de.equals("Celsius (C°)")) {
            if (para.equals("Celsius (C°)")) {
                txtfieldTempFinal.setText(String.format("%.2f", valor) + "°C");
            } else if (para.equals("Fahrenheit (F°)")) {
                txtfieldTempFinal.setText(String.format("%.2f", (valor * 9 / 5) + 32) + "°F");
            } else if (para.equals("Kelvin (K°)"))
                txtfieldTempFinal.setText(String.format("%.2f", valor + 273.15) + "°K");
        }


        //De = Fahrenheit
        if (de.equals("Fahrenheit (F°)")) {
            if (para.equals("Fahrenheit (F°)")) {
                txtfieldTempFinal.setText(String.format("%.2f", valor) + "°F");
            } else if (para.equals("Celsius (C°)")) {
                txtfieldTempFinal.setText(String.format("%.2f", (valor - 32) * 5 / 9) + "°C");
            } else if (para.equals("Kelvin (K°)"))
                txtfieldTempFinal.setText(String.format("%.2f", (valor - 32) * 5 / 9 + 273.15) + "°K");
        }

        //De = Kelvin
        if (de.equals("Kelvin (K°)")) {
            if (para.equals("Kelvin (K°)")) {
                txtfieldTempFinal.setText(String.format("%.2f", valor) + "°K");
            } else if (para.equals("Celsius (C°)")) {
                txtfieldTempFinal.setText(String.format("%.2f", valor - 273.15) + "°C");
            } else if (para.equals("Fahrenheit (F°)"))
                txtfieldTempFinal.setText(String.format("%.2f", (valor - 273.15) * 9 / 5 + 32) + "°F");
        }

    }


    @FXML
    private void Limpar () {

        txtfieldTempInicial.setText(null);
        txtfieldTempFinal.setText(null);

    }
}
