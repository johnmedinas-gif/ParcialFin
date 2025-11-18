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
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

public class AppointmentsController {

    @FXML private ComboBox<Patient> cbPatient;
    @FXML private ComboBox<Doctor> cbDoctor;
    @FXML private DatePicker dpDate;
    @FXML private TextField txtTime;
    @FXML private TextField txtPrice;
    @FXML private TableView<Appointment> appointmentsTable;

    @FXML private TableColumn<Appointment, String> colPatient;
    @FXML private TableColumn<Appointment, String> colDoctor;
    @FXML private TableColumn<Appointment, LocalDate> colDate;
    @FXML private TableColumn<Appointment, LocalTime> colTime;
    @FXML private TableColumn<Appointment, Double> colPrice;

    private ObservableList<Appointment> appointmentList = FXCollections.observableArrayList();

    // Dummy Data source (assuming these are populated by other controllers or a data service)
    private ObservableList<Patient> patientList = FXCollections.observableArrayList(
            new Patient("P001", "Alice", "Smith", "555-0101", "Allergy"),
            new Patient("P002", "Bob", "Johnson", "555-0202", "Diabetic")
    );
    private ObservableList<Doctor> doctorList = FXCollections.observableArrayList(
            new Doctor("D101", "Emma", "White", "555-1111", "Pediatrics", "L-9001"),
            new Doctor("D102", "David", "Brown", "555-2222", "Cardiology", "L-9002")
    );


    @FXML
    public void initialize() {
        // Populate ComboBoxes
        cbPatient.setItems(patientList);
        cbDoctor.setItems(doctorList);

        // Setup table columns
        colPatient.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPatientName()));
        colDoctor.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDoctorName()));
        colDate.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getDate()));
        colTime.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getTime()));

        // Format price column for currency display
        colPrice.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrice()));
        colPrice.setCellFactory(column -> new TableCell<Appointment, Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(String.format("$%.2f", item));
                }
            }
        });

        // Load dummy appointments
        appointmentList.add(new Appointment(patientList.get(0), doctorList.get(0), LocalDate.now(), LocalTime.of(10, 0), 60.00));
        appointmentsTable.setItems(appointmentList);
    }

    @FXML
    private void handleScheduleAppointment() {
        try {
            Patient patient = cbPatient.getSelectionModel().getSelectedItem();
            Doctor doctor = cbDoctor.getSelectionModel().getSelectedItem();
            LocalDate date = dpDate.getValue();
            LocalTime time = LocalTime.parse(txtTime.getText(), DateTimeFormatter.ofPattern("HH:mm"));
            double price = Double.parseDouble(txtPrice.getText());

            if (patient == null || doctor == null || date == null) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", "Please select a patient, a doctor, and a date.");
                return;
            }

            Appointment newAppointment = new Appointment(patient, doctor, date, time, price);
            appointmentList.add(newAppointment);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Appointment scheduled successfully.");

        } catch (DateTimeParseException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Time must be in HH:mm format (e.g., 09:30).");
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Price must be a valid number.");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "An unexpected error occurred: " + e.getMessage());
        }
    }

    @FXML
    private void handleDeleteAppointment() {
        Appointment selected = appointmentsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            appointmentList.remove(selected);
        }
    }

    private void clearFields() {
        cbPatient.getSelectionModel().clearSelection();
        cbDoctor.getSelectionModel().clearSelection();
        dpDate.setValue(null);
        txtTime.clear();
        txtPrice.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
