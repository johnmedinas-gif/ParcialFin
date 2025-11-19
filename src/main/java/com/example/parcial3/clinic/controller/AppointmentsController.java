package com.example.parcial3.clinic.controller;

import com.example.parcial3.clinic.model.Appointment;
import com.example.parcial3.clinic.model.Doctor;
import com.example.parcial3.clinic.model.Patient;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AppointmentsController {

    @FXML private ComboBox<Patient> cbPatient;
    @FXML private ComboBox<Doctor> cbDoctor;
    @FXML private DatePicker dpDate;
    @FXML private TextField txtTime;
    @FXML private TextField txtPrice;
    @FXML private TableView<Appointment> appointmentsTable;
    @FXML private TableColumn<Appointment, Patient> colPatient;
    @FXML private TableColumn<Appointment, Doctor> colDoctor;
    @FXML private TableColumn<Appointment, String> colDate;
    @FXML private TableColumn<Appointment, String> colTime;
    @FXML private TableColumn<Appointment, Double> colPrice;

    private final ObservableList<Appointment> appointmentList = FXCollections.observableArrayList();

    private static final DateTimeFormatter DISPLAY_TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    @FXML
    public void initialize() {
        cbPatient.setItems(PatientsController.getPatientList());
        cbDoctor.setItems(DoctorsController.getDoctorList());

        colPatient.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPatient()));
        colDoctor.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getDoctor()));

        colDate.setCellValueFactory(cellData -> {
            if (cellData.getValue().getDate() != null) {
                return new SimpleStringProperty(cellData.getValue().getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }
            return new SimpleStringProperty("");
        });


        colTime.setCellValueFactory(cellData -> {
            LocalTime time = cellData.getValue().getTime();
            if (time != null) {
                return new SimpleStringProperty(time.format(DISPLAY_TIME_FORMATTER));
            }
            return new SimpleStringProperty("");
        });

        colPrice.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrice()));

        appointmentsTable.setItems(appointmentList);
    }

    @FXML
    private void handleScheduleAppointment() {
        Patient patient = cbPatient.getSelectionModel().getSelectedItem();
        Doctor doctor = cbDoctor.getSelectionModel().getSelectedItem();
        String timeInput = txtTime.getText();

        if (patient == null || doctor == null || dpDate.getValue() == null || timeInput.isEmpty() || txtPrice.getText().isEmpty()) {
            showAlert("Error", "Por favor, complete todos los campos de la cita.", Alert.AlertType.ERROR);
            return;
        }

        try {
            LocalTime.parse(timeInput, DISPLAY_TIME_FORMATTER);


            Appointment newAppointment = new Appointment(
                    patient,
                    doctor,
                    dpDate.getValue(),
                    timeInput,
                    Double.parseDouble(txtPrice.getText())
            );
            appointmentList.add(newAppointment);


            cbPatient.getSelectionModel().clearSelection();
            cbDoctor.getSelectionModel().clearSelection();
            dpDate.setValue(null);
            txtTime.clear();
            txtPrice.clear();

        } catch (DateTimeParseException e) {
            showAlert("Error de Formato de Hora", "La hora debe ingresarse en formato HH:mm (24 horas). Ejemplo: 09:30 o 14:00.", Alert.AlertType.ERROR);
        } catch (NumberFormatException e) {
            showAlert("Error de Formato de Precio", "El precio debe ser un número válido.", Alert.AlertType.ERROR);
        } catch (Exception e) {
            showAlert("Error Desconocido", "Ocurrió un error al guardar la cita: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleDeleteAppointment() {
        Appointment selected = appointmentsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            appointmentList.remove(selected);
        }
    }


    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}