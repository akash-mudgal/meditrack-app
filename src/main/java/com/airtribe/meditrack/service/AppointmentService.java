package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.AIHelper;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing Appointment operations.
 * Demonstrates complex business logic and service orchestration.
 */
public class AppointmentService {
    
    private final DataStore<Appointment> appointmentStore;
    private final DataStore<Bill> billStore;
    private final DoctorService doctorService;
    private final PatientService patientService;
    
    /**
     * Constructor.
     */
    public AppointmentService(DoctorService doctorService, PatientService patientService) {
        this.appointmentStore = new DataStore<>("AppointmentStore");
        this.billStore = new DataStore<>("BillStore");
        this.doctorService = doctorService;
        this.patientService = patientService;
    }
    
    /**
     * Schedule a new appointment.
     */
    public Appointment scheduleAppointment(String patientId, String doctorId, 
                                          LocalDateTime dateTime, String symptoms) 
                                          throws InvalidDataException {
        // Validate patient and doctor exist
        Patient patient = patientService.getPatientById(patientId);
        Doctor doctor = doctorService.getDoctorById(doctorId);
        
        if (patient == null) {
            throw new InvalidDataException("Patient not found: " + patientId);
        }
        if (doctor == null) {
            throw new InvalidDataException("Doctor not found: " + doctorId);
        }
        if (!doctor.isAvailable()) {
            throw new InvalidDataException("Doctor is not available");
        }
        
        // Validate datetime
        if (DateUtil.isPastDateTime(dateTime)) {
            throw new InvalidDataException("Cannot schedule appointment in the past");
        }
        
        // Check for conflicts
        if (hasConflict(doctorId, dateTime)) {
            throw new InvalidDataException("Doctor already has an appointment at this time");
        }
        
        // Generate ID
        String appointmentId = IdGenerator.generateAppointmentId();
        
        // Create appointment
        Appointment appointment = new Appointment(appointmentId, patientId, doctorId, 
                                                  dateTime, symptoms);
        
        // AI suggestion
        String aiSuggestion = AIHelper.suggestDiagnosis(symptoms);
        appointment.setNotes("AI Suggestion: " + aiSuggestion);
        
        // Store appointment
        appointmentStore.add(appointmentId, appointment);
        
        System.out.println("✓ " + Constants.APPOINTMENT_CONFIRMED);
        System.out.println("  Appointment ID: " + appointmentId);
        System.out.println("  Scheduled for: " + DateUtil.formatDateTime(dateTime));
        
        return appointment;
    }
    
    /**
     * Check for appointment conflicts.
     */
    private boolean hasConflict(String doctorId, LocalDateTime dateTime) {
        return getAllAppointments().stream()
                .filter(a -> a.getDoctorId().equals(doctorId))
                .filter(a -> "SCHEDULED".equals(a.getStatus()))
                .anyMatch(a -> Math.abs(java.time.Duration.between(
                    a.getAppointmentDateTime(), dateTime).toMinutes()) 
                    < Constants.APPOINTMENT_DURATION_MINUTES);
    }
    
    /**
     * Get appointment by ID.
     */
    public Appointment getAppointmentById(String appointmentId) 
            throws AppointmentNotFoundException {
        Appointment appointment = appointmentStore.get(appointmentId);
        if (appointment == null) {
            throw new AppointmentNotFoundException("Appointment not found: " + appointmentId);
        }
        return appointment;
    }
    
    /**
     * Complete an appointment.
     */
    public void completeAppointment(String appointmentId, String diagnosis, 
                                    String prescription) 
                                    throws AppointmentNotFoundException {
        Appointment appointment = getAppointmentById(appointmentId);
        
        if (!"SCHEDULED".equals(appointment.getStatus())) {
            throw new IllegalStateException("Appointment is not in scheduled state");
        }
        
        appointment.complete(diagnosis, prescription);
        
        // Generate bill
        generateBill(appointment);
        
        System.out.println("✓ Appointment completed successfully");
    }
    
    /**
     * Cancel an appointment.
     */
    public void cancelAppointment(String appointmentId) 
            throws AppointmentNotFoundException {
        Appointment appointment = getAppointmentById(appointmentId);
        appointment.cancel();
        System.out.println("✓ " + Constants.APPOINTMENT_CANCELLED);
    }
    
    /**
     * Generate bill for appointment.
     */
    private Bill generateBill(Appointment appointment) {
        Doctor doctor = doctorService.getDoctorById(appointment.getDoctorId());
        
        String billId = IdGenerator.generateBillId();
        Bill bill = new Bill(billId, appointment.getAppointmentId(), 
                           appointment.getPatientId(), 
                           doctor.getConsultationFee(), 
                           Constants.TAX_RATE);
        
        billStore.add(billId, bill);
        
        System.out.println("  Bill generated: " + billId + " | Amount: ₹" + bill.getTotalAmount());
        
        return bill;
    }
    
    /**
     * Get all appointments.
     */
    public List<Appointment> getAllAppointments() {
        return appointmentStore.getAll().values().stream()
                .collect(Collectors.toList());
    }
    
    /**
     * Get appointments by patient.
     */
    public List<Appointment> getAppointmentsByPatient(String patientId) {
        return getAllAppointments().stream()
                .filter(a -> a.getPatientId().equals(patientId))
                .collect(Collectors.toList());
    }
    
    /**
     * Get appointments by doctor.
     */
    public List<Appointment> getAppointmentsByDoctor(String doctorId) {
        return getAllAppointments().stream()
                .filter(a -> a.getDoctorId().equals(doctorId))
                .collect(Collectors.toList());
    }
    
    /**
     * Get scheduled appointments.
     */
    public List<Appointment> getScheduledAppointments() {
        return getAllAppointments().stream()
                .filter(a -> "SCHEDULED".equals(a.getStatus()))
                .sorted((a1, a2) -> a1.getAppointmentDateTime().compareTo(a2.getAppointmentDateTime()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get upcoming appointments.
     */
    public List<Appointment> getUpcomingAppointments() {
        return getScheduledAppointments().stream()
                .filter(a -> DateUtil.isFutureDateTime(a.getAppointmentDateTime()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get bill by ID.
     */
    public Bill getBillById(String billId) {
        return billStore.get(billId);
    }
    
    /**
     * Get bills by patient.
     */
    public List<Bill> getBillsByPatient(String patientId) {
        return billStore.getAll().values().stream()
                .filter(b -> b.getPatientId().equals(patientId))
                .collect(Collectors.toList());
    }
    
    /**
     * Process payment for bill.
     */
    public boolean processPayment(String billId, double amount, String paymentMode) {
        Bill bill = getBillById(billId);
        if (bill != null) {
            boolean success = bill.processPayment(amount);
            if (success) {
                bill.setPaymentMode(paymentMode);
                System.out.println("✓ Payment processed successfully");
                System.out.println("  Bill ID: " + billId);
                System.out.println("  Amount: ₹" + amount);
                System.out.println("  Mode: " + paymentMode);
            }
            return success;
        }
        return false;
    }
    
    /**
     * Display appointment details.
     */
    public void displayAppointment(String appointmentId) 
            throws AppointmentNotFoundException {
        Appointment appointment = getAppointmentById(appointmentId);
        Patient patient = patientService.getPatientById(appointment.getPatientId());
        Doctor doctor = doctorService.getDoctorById(appointment.getDoctorId());
        
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              APPOINTMENT DETAILS                      ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ Appointment ID: " + appointment.getAppointmentId());
        System.out.println("║ Status: " + appointment.getStatus());
        System.out.println("║ Date & Time: " + DateUtil.formatDateTime(appointment.getAppointmentDateTime()));
        System.out.println("║");
        System.out.println("║ Patient: " + patient.getName() + " (" + patient.getId() + ")");
        System.out.println("║ Doctor: Dr. " + doctor.getName() + " - " + doctor.getSpecialization());
        System.out.println("║");
        System.out.println("║ Symptoms: " + appointment.getSymptoms());
        if (appointment.getDiagnosis() != null) {
            System.out.println("║ Diagnosis: " + appointment.getDiagnosis());
        }
        if (appointment.getPrescription() != null) {
            System.out.println("║ Prescription: " + appointment.getPrescription());
        }
        if (appointment.getNotes() != null) {
            System.out.println("║ Notes: " + appointment.getNotes());
        }
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }
    
    /**
     * Display all appointments.
     */
    public void displayAllAppointments() {
        List<Appointment> appointments = getAllAppointments();
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(100));
        System.out.println("                                APPOINTMENTS");
        System.out.println("=".repeat(100));
        System.out.printf("%-12s %-12s %-12s %-20s %-15s%n", 
                         "Appt ID", "Patient ID", "Doctor ID", "Date & Time", "Status");
        System.out.println("-".repeat(100));
        
        for (Appointment apt : appointments) {
            System.out.printf("%-12s %-12s %-12s %-20s %-15s%n",
                            apt.getAppointmentId(),
                            apt.getPatientId(),
                            apt.getDoctorId(),
                            DateUtil.formatDateTime(apt.getAppointmentDateTime()),
                            apt.getStatus());
        }
        System.out.println("=".repeat(100));
    }
    
    /**
     * Get total appointments count.
     */
    public int getTotalAppointments() {
        return appointmentStore.size();
    }
    
    /**
     * Get data stores (for serialization).
     */
    public DataStore<Appointment> getAppointmentStore() {
        return appointmentStore;
    }
    
    public DataStore<Bill> getBillStore() {
        return billStore;
    }
}
