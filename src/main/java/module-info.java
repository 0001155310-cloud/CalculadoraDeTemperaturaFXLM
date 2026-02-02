module com.example.calculadoradetemperaturafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.calculadoradetemperaturafx to javafx.fxml;
    exports com.example.calculadoradetemperaturafx;
}