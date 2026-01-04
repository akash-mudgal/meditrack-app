package com.airtribe.meditrack.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Doctor entity extending Person.
 * Demonstrates inheritance and polymorphism.
 */
public class Doctor extends Person {
    
    private static final long serialVersionUID = 1L;
    
    private String specialization;
    private String licenseNumber;
    private int experienceYears;
    private double consultationFee;
    private List<String> availableSlots;
    private boolean isAvailable;
    
    /**
     * Default constructor.
     */
    public Doctor() {
        super();
        this.availableSlots = new ArrayList<>();
        this.isAvailable = true;
    }
    
    /**
     * Parameterized constructor.
     */
    public Doctor(String id, String name, int age, String gender, 
                  String phoneNumber, String email, String address,
                  String specialization, String licenseNumber, 
                  int experienceYears, double consultationFee) {
        super(id, name, age, gender, phoneNumber, email, address);
        this.specialization = specialization;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
        this.consultationFee = consultationFee;
        this.availableSlots = new ArrayList<>();
        this.isAvailable = true;
    }
    
    // Getters and Setters
    public String getSpecialization() {
        return specialization;
    }
    
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    
    public String getLicenseNumber() {
        return licenseNumber;
    }
    
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    
    public int getExperienceYears() {
        return experienceYears;
    }
    
    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }
    
    public double getConsultationFee() {
        return consultationFee;
    }
    
    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }
    
    public List<String> getAvailableSlots() {
        return new ArrayList<>(availableSlots); // Defensive copy
    }
    
    public void setAvailableSlots(List<String> availableSlots) {
        this.availableSlots = new ArrayList<>(availableSlots);
    }
    
    public void addAvailableSlot(String slot) {
        this.availableSlots.add(slot);
    }
    
    public void removeAvailableSlot(String slot) {
        this.availableSlots.remove(slot);
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║         DOCTOR INFORMATION            ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ ID: " + id);
        System.out.println("║ Name: " + name);
        System.out.println("║ Specialization: " + specialization);
        System.out.println("║ License: " + licenseNumber);
        System.out.println("║ Experience: " + experienceYears + " years");
        System.out.println("║ Fee: ₹" + consultationFee);
        System.out.println("║ Contact: " + phoneNumber);
        System.out.println("║ Email: " + email);
        System.out.println("║ Status: " + (isAvailable ? "Available" : "Not Available"));
        System.out.println("╚════════════════════════════════════════╝");
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Doctor doctor = (Doctor) o;
        return Objects.equals(licenseNumber, doctor.licenseNumber);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), licenseNumber);
    }
    
    @Override
    public String toString() {
        return "Doctor{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", specialization='" + specialization + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", experienceYears=" + experienceYears +
                ", consultationFee=" + consultationFee +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
