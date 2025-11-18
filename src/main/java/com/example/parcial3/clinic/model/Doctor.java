package com.example.parcial3.clinic.model;


public class Doctor extends Person {
    private String specialty;
    private String professionalLicense;

    public Doctor(String id, String firstName, String lastName, String phone, String specialty, String professionalLicense) {
        super(id, firstName, lastName, phone);
        this.specialty = specialty;
        this.professionalLicense = professionalLicense;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getProfessionalLicense() {
        return professionalLicense;
    }

    public void setProfessionalLicense(String professionalLicense) {
        this.professionalLicense = professionalLicense;
    }
}