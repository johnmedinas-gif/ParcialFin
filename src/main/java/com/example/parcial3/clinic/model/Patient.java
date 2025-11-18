package com.example.parcial3.clinic.model;


public class Patient extends Person {
    private String medicalHistory;

    public Patient(String id, String firstName, String lastName, String phone, String medicalHistory) {
        super(id, firstName, lastName, phone);
        this.medicalHistory = medicalHistory;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }
}