package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing Patient operations.
 * Demonstrates service layer pattern and CRUD operations.
 */
public class PatientService implements Searchable<Patient> {
    
    private final DataStore<Patient> patientStore;
    
    /**
     * Constructor.
     */
    public PatientService() {
        this.patientStore = new DataStore<>("PatientStore");
    }
    
    /**
     * Register a new patient.
     */
    public Patient registerPatient(String name, int age, String gender, String phoneNumber,
                                   String email, String address, String bloodGroup,
                                   String emergencyContact, String insuranceId) 
                                   throws InvalidDataException {
        // Validate inputs
        Validator.isValidName(name);
        Validator.isValidAge(age);
        Validator.isValidGender(gender);
        Validator.isValidPhoneNumber(phoneNumber);
        Validator.isValidEmail(email);
        Validator.isValidBloodGroup(bloodGroup);
        Validator.isValidPhoneNumber(emergencyContact);
        
        // Generate ID
        String patientId = IdGenerator.generatePatientId();
        
        // Create patient
        Patient patient = new Patient(patientId, name, age, gender, phoneNumber, email,
                                     address, bloodGroup, emergencyContact, insuranceId);
        
        // Store patient
        patientStore.add(patientId, patient);
        
        return patient;
    }
    
    /**
     * Get patient by ID.
     */
    public Patient getPatientById(String patientId) {
        return patientStore.get(patientId);
    }
    
    /**
     * Update patient information.
     */
    public boolean updatePatient(Patient patient) throws InvalidDataException {
        if (patient == null || patient.getId() == null) {
            throw new InvalidDataException("Invalid patient data");
        }
        
        if (!patientStore.contains(patient.getId())) {
            return false;
        }
        
        patientStore.add(patient.getId(), patient);
        return true;
    }
    
    /**
     * Remove patient.
     */
    public boolean removePatient(String patientId) {
        return patientStore.remove(patientId) != null;
    }
    
    /**
     * Get all patients.
     */
    public List<Patient> getAllPatients() {
        return patientStore.getAll().values().stream()
                .collect(Collectors.toList());
    }
    
    /**
     * Get patients by blood group.
     */
    public List<Patient> getPatientsByBloodGroup(String bloodGroup) {
        return getAllPatients().stream()
                .filter(p -> p.getBloodGroup().equalsIgnoreCase(bloodGroup))
                .collect(Collectors.toList());
    }
    
    /**
     * Add medical history to patient.
     */
    public boolean addMedicalHistory(String patientId, String record) {
        Patient patient = getPatientById(patientId);
        if (patient != null) {
            patient.addMedicalHistory(record);
            return true;
        }
        return false;
    }
    
    /**
     * Add allergy to patient.
     */
    public boolean addAllergy(String patientId, String allergy) {
        Patient patient = getPatientById(patientId);
        if (patient != null) {
            patient.addAllergy(allergy);
            return true;
        }
        return false;
    }
    
    @Override
    public List<Patient> searchByName(String name) {
        return getAllPatients().stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    @Override
    public Patient searchById(String id) {
        return getPatientById(id);
    }
    
    /**
     * Get total number of patients.
     */
    public int getTotalPatients() {
        return patientStore.size();
    }
    
    /**
     * Display all patients.
     */
    public void displayAllPatients() {
        List<Patient> patients = getAllPatients();
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                         REGISTERED PATIENTS");
        System.out.println("=".repeat(80));
        
        for (Patient patient : patients) {
            patient.displayInfo();
            System.out.println();
        }
    }
    
    /**
     * Get data store (for serialization).
     */
    public DataStore<Patient> getDataStore() {
        return patientStore;
    }
}
