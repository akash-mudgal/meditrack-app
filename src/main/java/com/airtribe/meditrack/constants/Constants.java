package com.airtribe.meditrack.constants;

/**
 * Application-wide constants for MediTrack system.
 */
public final class Constants {
    
    // Prevent instantiation
    private Constants() {
        throw new AssertionError("Cannot instantiate Constants class");
    }
    
    // File paths
    public static final String DATA_DIR = "data/";
    public static final String DOCTORS_FILE = DATA_DIR + "doctors.csv";
    public static final String PATIENTS_FILE = DATA_DIR + "patients.csv";
    public static final String APPOINTMENTS_FILE = DATA_DIR + "appointments.csv";
    public static final String SERIALIZED_DATA = DATA_DIR + "meditrack.ser";
    
    // Date formats
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm";
    
    // Validation constants
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 100;
    public static final int PHONE_LENGTH = 10;
    public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    public static final String PHONE_REGEX = "^[0-9]{10}$";
    
    // Appointment constants
    public static final int APPOINTMENT_DURATION_MINUTES = 30;
    public static final String[] APPOINTMENT_STATUSES = {"SCHEDULED", "COMPLETED", "CANCELLED"};
    
    // Billing constants
    public static final double DEFAULT_CONSULTATION_FEE = 500.0;
    public static final double TAX_RATE = 0.18; // 18% GST
    
    // Doctor specializations
    public static final String[] SPECIALIZATIONS = {
        "General Physician", "Cardiologist", "Dermatologist", 
        "Pediatrician", "Orthopedic", "Neurologist", "ENT"
    };
    
    // Messages
    public static final String APPOINTMENT_CONFIRMED = "Appointment confirmed successfully";
    public static final String APPOINTMENT_CANCELLED = "Appointment cancelled successfully";
    public static final String INVALID_INPUT = "Invalid input provided";
    public static final String NOT_FOUND = "Record not found";
}
