package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing Doctor operations.
 * Demonstrates service layer pattern and business logic.
 */
public class DoctorService implements Searchable<Doctor> {
    
    private final DataStore<Doctor> doctorStore;
    
    /**
     * Constructor.
     */
    public DoctorService() {
        this.doctorStore = new DataStore<>("DoctorStore");
    }
    
    /**
     * Register a new doctor.
     */
    public Doctor registerDoctor(String name, int age, String gender, String phoneNumber,
                                 String email, String address, String specialization,
                                 String licenseNumber, int experienceYears, 
                                 double consultationFee) throws InvalidDataException {
        // Validate inputs
        Validator.isValidName(name);
        Validator.isValidAge(age);
        Validator.isValidGender(gender);
        Validator.isValidPhoneNumber(phoneNumber);
        Validator.isValidEmail(email);
        Validator.isNonEmpty(specialization, "Specialization");
        Validator.isNonEmpty(licenseNumber, "License Number");
        Validator.isValidFee(consultationFee);
        
        // Generate ID
        String doctorId = IdGenerator.generateDoctorId();
        
        // Create doctor
        Doctor doctor = new Doctor(doctorId, name, age, gender, phoneNumber, email, 
                                   address, specialization, licenseNumber, 
                                   experienceYears, consultationFee);
        
        // Store doctor
        doctorStore.add(doctorId, doctor);
        
        return doctor;
    }
    
    /**
     * Get doctor by ID.
     */
    public Doctor getDoctorById(String doctorId) {
        return doctorStore.get(doctorId);
    }
    
    /**
     * Update doctor information.
     */
    public boolean updateDoctor(Doctor doctor) throws InvalidDataException {
        if (doctor == null || doctor.getId() == null) {
            throw new InvalidDataException("Invalid doctor data");
        }
        
        if (!doctorStore.contains(doctor.getId())) {
            return false;
        }
        
        doctorStore.add(doctor.getId(), doctor);
        return true;
    }
    
    /**
     * Remove doctor.
     */
    public boolean removeDoctor(String doctorId) {
        return doctorStore.remove(doctorId) != null;
    }
    
    /**
     * Get all doctors.
     */
    public List<Doctor> getAllDoctors() {
        return doctorStore.getAll().values().stream()
                .collect(Collectors.toList());
    }
    
    /**
     * Get doctors by specialization.
     */
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return getAllDoctors().stream()
                .filter(d -> d.getSpecialization().equalsIgnoreCase(specialization))
                .collect(Collectors.toList());
    }
    
    /**
     * Get available doctors.
     */
    public List<Doctor> getAvailableDoctors() {
        return getAllDoctors().stream()
                .filter(Doctor::isAvailable)
                .collect(Collectors.toList());
    }
    
    /**
     * Toggle doctor availability.
     */
    public boolean toggleAvailability(String doctorId) {
        Doctor doctor = getDoctorById(doctorId);
        if (doctor != null) {
            doctor.setAvailable(!doctor.isAvailable());
            return true;
        }
        return false;
    }
    
    @Override
    public List<Doctor> searchByName(String name) {
        return getAllDoctors().stream()
                .filter(d -> d.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    @Override
    public Doctor searchById(String id) {
        return getDoctorById(id);
    }
    
    /**
     * Get total number of doctors.
     */
    public int getTotalDoctors() {
        return doctorStore.size();
    }
    
    /**
     * Display all doctors.
     */
    public void displayAllDoctors() {
        List<Doctor> doctors = getAllDoctors();
        if (doctors.isEmpty()) {
            System.out.println("No doctors registered.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                         REGISTERED DOCTORS");
        System.out.println("=".repeat(80));
        
        for (Doctor doctor : doctors) {
            doctor.displayInfo();
            System.out.println();
        }
    }
    
    /**
     * Get data store (for serialization).
     */
    public DataStore<Doctor> getDataStore() {
        return doctorStore;
    }
}
