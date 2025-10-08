module com.example.maquinaexpendedora {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.maquinaexpendedora to javafx.fxml;
    exports com.example.maquinaexpendedora;
}