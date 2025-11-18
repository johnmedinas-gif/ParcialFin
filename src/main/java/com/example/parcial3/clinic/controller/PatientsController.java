package com.example.parcial3.clinic.controller;

import com.example.parcial3.clinic.model.Patient;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class PatientsController {

    @FXML private TableView<Patient> patientsTable;
    @FXML private TextField txtId;
    @FXML private TextField txtFirstName;
    @FXML private TextField txtLastName;
    @FXML private TextField txtPhone;
    @FXML private TextField txtHistory;

    @FXML private TableColumn<Patient, String> colId;
    @FXML private TableColumn<Patient, String> colFirstName;
    @FXML private TableColumn<Patient, String> colLastName;
    @FXML private TableColumn<Patient, String> colPhone;
    @FXML private TableColumn<Patient, String> colHistory;


    private static final ObservableList<Patient> patientList = FXCollections.observableArrayList();

    // ➡️ DATOS INICIALES ACTUALIZADOS
    static {
        patientList.add(new Patient("P001", "Samuel", "Franco", "555-0101", "Alergia a la penicilina"));
        patientList.add(new Patient("P002", "Luisa", "Fernanda", "555-0202", "Diabética tipo 2"));
    }

    public static ObservableList<Patient> getPatientList() {
        return patientList;
    }

    @FXML
    public void initialize() {
        colId.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getId()));
        colFirstName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFirstName()));
        colLastName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getLastName()));
        colPhone.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPhone()));
        colHistory.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMedicalHistory()));

        patientsTable.setItems(patientList);
        txtId.setDisable(true);
        patientsTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> showPatientDetails(newValue));
    }

    private void showPatientDetails(Patient patient) {
        if (patient != null) {
            txtId.setText(patient.getId());
            txtFirstName.setText(patient.getFirstName());
            txtLastName.setText(patient.getLastName());
            txtPhone.setText(patient.getPhone());
            txtHistory.setText(patient.getMedicalHistory());
        } else {
            clearFields();
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        txtPhone.setText("");
        txtHistory.setText("");
    }

    @FXML
    private void handleAddPatient() {
        String newId = "P" + String.format("%03d", patientList.size() + 1);
        Patient newPatient = new Patient(
                newId,
                txtFirstName.getText(),
                txtLastName.getText(),
                txtPhone.getText(),
                txtHistory.getText()
        );
        patientList.add(newPatient);
        clearFields();
    }

    @FXML
    private void handleUpdatePatient() {
        Patient selected = patientsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setFirstName(txtFirstName.getText());
            selected.setLastName(txtLastName.getText());
            selected.setPhone(txtPhone.getText());
            selected.setMedicalHistory(txtHistory.getText());
            patientsTable.refresh();
        }
    }

    @FXML
    private void handleDeletePatient() {
        Patient selected = patientsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            patientList.remove(selected);
            clearFields();
        }
    }
}