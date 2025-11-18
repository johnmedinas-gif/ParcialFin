package com.example.parcial3.clinic.controller;

import com.example.parcial3.clinic.model.Doctor;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class DoctorsController {

    @FXML private TableView<Doctor> doctorsTable;
    @FXML private TextField txtId;
    @FXML private TextField txtFirstName;
    @FXML private TextField txtLastName;
    @FXML private TextField txtPhone;
    @FXML private TextField txtSpecialty;
    @FXML private TextField txtLicense;

    @FXML private TableColumn<Doctor, String> colId;
    @FXML private TableColumn<Doctor, String> colFirstName;
    @FXML private TableColumn<Doctor, String> colLastName;
    @FXML private TableColumn<Doctor, String> colSpecialty;
    @FXML private TableColumn<Doctor, String> colLicense;

    private static final ObservableList<Doctor> doctorList = FXCollections.observableArrayList();

    // ➡️ DATOS INICIALES ACTUALIZADOS
    static {
        doctorList.add(new Doctor("D101", "Ricardo", "Gómez", "555-1111", "Pediatría", "L-9001"));
        doctorList.add(new Doctor("D102", "Adriana", "Rojas", "555-2222", "Cardiología", "L-9002"));
    }

    public static ObservableList<Doctor> getDoctorList() {
        return doctorList;
    }

    @FXML
    public void initialize() {
        colId.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getId()));
        colFirstName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFirstName()));
        colLastName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getLastName()));
        colSpecialty.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getSpecialty()));
        colLicense.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getProfessionalLicense()));

        doctorsTable.setItems(doctorList);
        txtId.setDisable(true);
        doctorsTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> showDoctorDetails(newValue));
    }

    private void showDoctorDetails(Doctor doctor) {
        if (doctor != null) {
            txtId.setText(doctor.getId());
            txtFirstName.setText(doctor.getFirstName());
            txtLastName.setText(doctor.getLastName());
            txtPhone.setText(doctor.getPhone());
            txtSpecialty.setText(doctor.getSpecialty());
            txtLicense.setText(doctor.getProfessionalLicense());
        } else {
            clearFields();
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        txtPhone.setText("");
        txtSpecialty.setText("");
        txtLicense.setText("");
    }

    @FXML
    private void handleAddDoctor() {
        String newId = "D" + String.format("%03d", doctorList.size() + 101);
        Doctor newDoctor = new Doctor(
                newId,
                txtFirstName.getText(),
                txtLastName.getText(),
                txtPhone.getText(),
                txtSpecialty.getText(),
                txtLicense.getText()
        );
        doctorList.add(newDoctor);
        clearFields();
    }

    @FXML
    private void handleUpdateDoctor() {
        Doctor selected = doctorsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setFirstName(txtFirstName.getText());
            selected.setLastName(txtLastName.getText());
            selected.setPhone(txtPhone.getText());
            selected.setSpecialty(txtSpecialty.getText());
            selected.setProfessionalLicense(txtLicense.getText());
            doctorsTable.refresh();
        }
    }

    @FXML
    private void handleDeleteDoctor() {
        Doctor selected = doctorsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            doctorList.remove(selected);
            clearFields();
        }
    }
}

