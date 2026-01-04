package com.airtribe.meditrack;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.util.DateUtil;

import java.time.LocalDateTime;
import java.util.Scanner;

/**
 * Main application class for MediTrack system.
 * Demonstrates console-based user interface and system integration.
 */
public class Main {
    
    private static final DoctorService doctorService = new DoctorService();
    private static final PatientService patientService = new PatientService();
    private static final AppointmentService appointmentService = 
        new AppointmentService(doctorService, patientService);
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        printWelcomeBanner();
        
        // Load sample data
        loadSampleData();
        
        boolean running = true;
        while (running) {
            try {
                displayMainMenu();
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1:
                        manageDoctor();
                        break;
                    case 2:
                        managePatients();
                        break;
                    case 3:
                        manageAppointments();
                        break;
                    case 4:
                        viewReports();
                        break;
                    case 5:
                        runDemo();
                        break;
                    case 0:
                        running = false;
                        System.out.println("\n✓ Thank you for using MediTrack! Goodbye.\n");
                        break;
                    default:
                        System.out.println("❌ Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
    
    private static void printWelcomeBanner() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("███╗   ███╗███████╗██████╗ ██╗████████╗██████╗  █████╗  ██████╗██╗  ██╗");
        System.out.println("████╗ ████║██╔════╝██╔══██╗██║╚══██╔══╝██╔══██╗██╔══██╗██╔════╝██║ ██╔╝");
        System.out.println("██╔████╔██║█████╗  ██║  ██║██║   ██║   ██████╔╝███████║██║     █████╔╝ ");
        System.out.println("██║╚██╔╝██║██╔══╝  ██║  ██║██║   ██║   ██╔══██╗██╔══██║██║     ██╔═██╗ ");
        System.out.println("██║ ╚═╝ ██║███████╗██████╔╝██║   ██║   ██║  ██║██║  ██║╚██████╗██║  ██╗");
        System.out.println("╚═╝     ╚═╝╚══════╝╚═════╝ ╚═╝   ╚═╝   ╚═╝  ╚═╝╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝");
        System.out.println("=".repeat(80));
        System.out.println("          Clinic & Appointment Management System - Version 1.0");
        System.out.println("=".repeat(80) + "\n");
    }
    
    private static void displayMainMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║            MAIN MENU                  ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1. Manage Doctors                     ║");
        System.out.println("║ 2. Manage Patients                    ║");
        System.out.println("║ 3. Manage Appointments                ║");
        System.out.println("║ 4. View Reports                       ║");
        System.out.println("║ 5. Run Demo                           ║");
        System.out.println("║ 0. Exit                               ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Enter your choice: ");
    }
    
    private static void manageDoctor() {
        System.out.println("\n--- Doctor Management ---");
        System.out.println("1. Register New Doctor");
        System.out.println("2. View All Doctors");
        System.out.println("3. Search Doctor");
        System.out.print("Enter choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            
            switch (choice) {
                case 1:
                    registerDoctor();
                    break;
                case 2:
                    doctorService.displayAllDoctors();
                    break;
                case 3:
                    searchDoctor();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void registerDoctor() throws InvalidDataException {
        System.out.println("\n--- Register New Doctor ---");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        
        System.out.print("Gender (M/F): ");
        String gender = scanner.nextLine().trim();
        
        System.out.print("Phone Number (10 digits): ");
        String phone = scanner.nextLine().trim();
        
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        
        System.out.print("Address: ");
        String address = scanner.nextLine().trim();
        
        System.out.print("Specialization: ");
        String specialization = scanner.nextLine().trim();
        
        System.out.print("License Number: ");
        String license = scanner.nextLine().trim();
        
        System.out.print("Experience (years): ");
        int experience = Integer.parseInt(scanner.nextLine().trim());
        
        System.out.print("Consultation Fee: ");
        double fee = Double.parseDouble(scanner.nextLine().trim());
        
        Doctor doctor = doctorService.registerDoctor(name, age, gender, phone, email, 
                                                     address, specialization, license, 
                                                     experience, fee);
        
        System.out.println("\n✓ Doctor registered successfully!");
        System.out.println("  Doctor ID: " + doctor.getId());
    }
    
    private static void searchDoctor() {
        System.out.print("Enter doctor name to search: ");
        String name = scanner.nextLine().trim();
        
        var doctors = doctorService.searchByName(name);
        if (doctors.isEmpty()) {
            System.out.println("No doctors found with name: " + name);
        } else {
            doctors.forEach(Doctor::displayInfo);
        }
    }
    
    private static void managePatients() {
        System.out.println("\n--- Patient Management ---");
        System.out.println("1. Register New Patient");
        System.out.println("2. View All Patients");
        System.out.println("3. Search Patient");
        System.out.print("Enter choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            
            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    patientService.displayAllPatients();
                    break;
                case 3:
                    searchPatient();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void registerPatient() throws InvalidDataException {
        System.out.println("\n--- Register New Patient ---");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        
        System.out.print("Gender (M/F): ");
        String gender = scanner.nextLine().trim();
        
        System.out.print("Phone Number (10 digits): ");
        String phone = scanner.nextLine().trim();
        
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        
        System.out.print("Address: ");
        String address = scanner.nextLine().trim();
        
        System.out.print("Blood Group (e.g., O+, A-, B+): ");
        String bloodGroup = scanner.nextLine().trim();
        
        System.out.print("Emergency Contact (10 digits): ");
        String emergencyContact = scanner.nextLine().trim();
        
        System.out.print("Insurance ID (optional): ");
        String insuranceId = scanner.nextLine().trim();
        
        Patient patient = patientService.registerPatient(name, age, gender, phone, email,
                                                        address, bloodGroup, emergencyContact,
                                                        insuranceId.isEmpty() ? null : insuranceId);
        
        System.out.println("\n✓ Patient registered successfully!");
        System.out.println("  Patient ID: " + patient.getId());
    }
    
    private static void searchPatient() {
        System.out.print("Enter patient name to search: ");
        String name = scanner.nextLine().trim();
        
        var patients = patientService.searchByName(name);
        if (patients.isEmpty()) {
            System.out.println("No patients found with name: " + name);
        } else {
            patients.forEach(Patient::displayInfo);
        }
    }
    
    private static void manageAppointments() {
        System.out.println("\n--- Appointment Management ---");
        System.out.println("1. Schedule New Appointment");
        System.out.println("2. View All Appointments");
        System.out.println("3. View Upcoming Appointments");
        System.out.println("4. Complete Appointment");
        System.out.println("5. Cancel Appointment");
        System.out.print("Enter choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            
            switch (choice) {
                case 1:
                    scheduleAppointment();
                    break;
                case 2:
                    appointmentService.displayAllAppointments();
                    break;
                case 3:
                    viewUpcomingAppointments();
                    break;
                case 4:
                    completeAppointment();
                    break;
                case 5:
                    cancelAppointment();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void scheduleAppointment() throws InvalidDataException {
        System.out.println("\n--- Schedule New Appointment ---");
        System.out.print("Patient ID: ");
        String patientId = scanner.nextLine().trim();
        
        System.out.print("Doctor ID: ");
        String doctorId = scanner.nextLine().trim();
        
        System.out.print("Date & Time (yyyy-MM-dd HH:mm): ");
        String dateTimeStr = scanner.nextLine().trim();
        LocalDateTime dateTime = DateUtil.parseDateTime(dateTimeStr);
        
        System.out.print("Symptoms: ");
        String symptoms = scanner.nextLine().trim();
        
        appointmentService.scheduleAppointment(patientId, doctorId, dateTime, symptoms);
    }
    
    private static void viewUpcomingAppointments() {
        var appointments = appointmentService.getUpcomingAppointments();
        if (appointments.isEmpty()) {
            System.out.println("No upcoming appointments.");
        } else {
            System.out.println("\n--- Upcoming Appointments ---");
            appointments.forEach(apt -> {
                try {
                    appointmentService.displayAppointment(apt.getAppointmentId());
                } catch (AppointmentNotFoundException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            });
        }
    }
    
    private static void completeAppointment() throws AppointmentNotFoundException {
        System.out.print("Appointment ID: ");
        String appointmentId = scanner.nextLine().trim();
        
        System.out.print("Diagnosis: ");
        String diagnosis = scanner.nextLine().trim();
        
        System.out.print("Prescription: ");
        String prescription = scanner.nextLine().trim();
        
        appointmentService.completeAppointment(appointmentId, diagnosis, prescription);
    }
    
    private static void cancelAppointment() throws AppointmentNotFoundException {
        System.out.print("Appointment ID: ");
        String appointmentId = scanner.nextLine().trim();
        
        appointmentService.cancelAppointment(appointmentId);
    }
    
    private static void viewReports() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║           SYSTEM REPORTS              ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ Total Doctors: " + doctorService.getTotalDoctors());
        System.out.println("║ Total Patients: " + patientService.getTotalPatients());
        System.out.println("║ Total Appointments: " + appointmentService.getTotalAppointments());
        System.out.println("║ Upcoming Appointments: " + 
                          appointmentService.getUpcomingAppointments().size());
        System.out.println("╚════════════════════════════════════════╝");
    }
    
    private static void runDemo() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                           RUNNING DEMO SCENARIO");
        System.out.println("=".repeat(80));
        
        System.out.println("\n📋 Current System Status:");
        viewReports();
        
        System.out.println("\n👨‍⚕️ Sample Doctors:");
        doctorService.getAllDoctors().stream().limit(2).forEach(Doctor::displayInfo);
        
        System.out.println("\n👤 Sample Patients:");
        patientService.getAllPatients().stream().limit(2).forEach(Patient::displayInfo);
        
        System.out.println("\n📅 Upcoming Appointments:");
        appointmentService.getUpcomingAppointments().stream()
            .limit(3)
            .forEach(apt -> {
                try {
                    appointmentService.displayAppointment(apt.getAppointmentId());
                } catch (AppointmentNotFoundException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            });
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                           DEMO COMPLETE");
        System.out.println("=".repeat(80));
    }
    
    private static void loadSampleData() {
        try {
            // Register sample doctors
            doctorService.registerDoctor("Dr. Rajesh Kumar", 45, "M", "9876543210",
                "rajesh.kumar@meditrack.com", "123 MG Road, Bangalore",
                "Cardiologist", "MED-2001-KAR-12345", 20, 1500.0);
            
            doctorService.registerDoctor("Dr. Priya Sharma", 38, "F", "9876543211",
                "priya.sharma@meditrack.com", "456 Park Street, Mumbai",
                "General Physician", "MED-2008-MAH-67890", 13, 800.0);
            
            doctorService.registerDoctor("Dr. Amit Patel", 42, "M", "9876543212",
                "amit.patel@meditrack.com", "789 FC Road, Pune",
                "Pediatrician", "MED-2005-MAH-11223", 17, 1000.0);
            
            // Register sample patients
            patientService.registerPatient("Rahul Verma", 32, "M", "9123456789",
                "rahul.verma@email.com", "12 Brigade Road, Bangalore",
                "O+", "9123456788", "INS-001");
            
            patientService.registerPatient("Anita Singh", 28, "F", "9123456790",
                "anita.singh@email.com", "34 Linking Road, Mumbai",
                "A+", "9123456791", "INS-002");
            
            patientService.registerPatient("Vijay Kumar", 45, "M", "9123456792",
                "vijay.kumar@email.com", "56 MG Road, Pune",
                "B+", "9123456793", null);
            
            // Schedule sample appointments
            appointmentService.scheduleAppointment("PAT2001", "DOC1001",
                LocalDateTime.now().plusDays(1).withHour(10).withMinute(0),
                "Chest pain and breathing difficulty");
            
            appointmentService.scheduleAppointment("PAT2002", "DOC1002",
                LocalDateTime.now().plusDays(2).withHour(14).withMinute(30),
                "Fever and cough for 3 days");
            
            appointmentService.scheduleAppointment("PAT2003", "DOC1003",
                LocalDateTime.now().plusDays(3).withHour(11).withMinute(0),
                "Child vaccination");
            
            System.out.println("✓ Sample data loaded successfully!\n");
            
        } catch (Exception e) {
            System.out.println("Warning: Could not load sample data - " + e.getMessage());
        }
    }
}
