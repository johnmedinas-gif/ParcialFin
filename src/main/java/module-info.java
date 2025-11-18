module com.example.parcial3 {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    exports com.example.parcial3.clinic;


    opens com.example.parcial3.clinic.controller to javafx.fxml;

    exports com.example.parcial3.clinic.model;
}