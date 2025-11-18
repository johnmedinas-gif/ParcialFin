package com.example.parcial3.clinic.controller;

import com.example.parcial3.clinic.ApplicationMain;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class DashboardController {

    @FXML
    private StackPane contentArea;


    private void loadView(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    ApplicationMain.class.getResource("/com/example/parcial3/" + fxmlFile)
            );
            Pane view = loader.load();
            contentArea.getChildren().setAll(view);
        } catch (IOException e) {
            System.err.println(" ERROR: Failed to load FXML: " + fxmlFile);
            System.err.println("Asegúrate que el archivo esté en resources/com/example/parcial3/");
            e.printStackTrace();
        }
    }

    @FXML
    void loadPatientsView(ActionEvent event) {
        loadView("PatientsView.fxml");
    }

    @FXML
    void loadDoctorsView(ActionEvent event) {
        loadView("DoctorsView.fxml");
    }

    @FXML
    void loadAppointmentsView(ActionEvent event) {
        loadView("AppointmentsView.fxml");
    }
}