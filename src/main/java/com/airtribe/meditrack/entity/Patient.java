package com.airtribe.meditrack.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * Patient entity extending Person.
 * Demonstrates inheritance and encapsulation.
 */
public class Patient extends Person {
    
    private static final long serialVersionUID = 1L;
    
    private String bloodGroup;
    private List<String> medicalHistory;
    private List<String> allergies;
    private String emergencyContact;
    private String insuranceId;
    
    /**
     * Default constructor.
     */
    public Patient() {
        super();
        this.medicalHistory = new ArrayList<>();
        this.allergies = new ArrayList<>();
    }
    
    /**
     * Parameterized constructor.
     */
    public Patient(String id, String name, int age, String gender, 
                   String phoneNumber, String email, String address,
                   String bloodGroup, String emergencyContact, String insuranceId) {
        super(id, name, age, gender, phoneNumber, email, address);
        this.bloodGroup = bloodGroup;
        this.emergencyContact = emergencyContact;
        this.insuranceId = insuranceId;
        this.medicalHistory = new ArrayList<>();
        this.allergies = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getBloodGroup() {
        return bloodGroup;
    }
    
    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }
    
    public List<String> getMedicalHistory() {
        return new ArrayList<>(medicalHistory); // Defensive copy
    }
    
    public void setMedicalHistory(List<String> medicalHistory) {
        this.medicalHistory = new ArrayList<>(medicalHistory);
    }
    
    public void addMedicalHistory(String record) {
        this.medicalHistory.add(record);
    }
    
    public List<String> getAllergies() {
        return new ArrayList<>(allergies); // Defensive copy
    }
    
    public void setAllergies(List<String> allergies) {
        this.allergies = new ArrayList<>(allergies);
    }
    
    public void addAllergy(String allergy) {
        this.allergies.add(allergy);
    }
    
    public String getEmergencyContact() {
        return emergencyContact;
    }
    
    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }
    
    public String getInsuranceId() {
        return insuranceId;
    }
    
    public void setInsuranceId(String insuranceId) {
        this.insuranceId = insuranceId;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║         PATIENT INFORMATION           ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ ID: " + id);
        System.out.println("║ Name: " + name);
        System.out.println("║ Age: " + age + " | Gender: " + gender);
        System.out.println("║ Blood Group: " + bloodGroup);
        System.out.println("║ Contact: " + phoneNumber);
        System.out.println("║ Email: " + email);
        System.out.println("║ Emergency Contact: " + emergencyContact);
        if (!allergies.isEmpty()) {
            System.out.println("║ Allergies: " + String.join(", ", allergies));
        }
        System.out.println("╚════════════════════════════════════════╝");
    }
    
    @Override
    public String toString() {
        return "Patient{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", emergencyContact='" + emergencyContact + '\'' +
                ", insuranceId='" + insuranceId + '\'' +
                '}';
    }
}
