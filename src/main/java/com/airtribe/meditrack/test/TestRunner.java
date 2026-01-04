package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.util.AIHelper;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Manual test runner for MediTrack system.
 * Demonstrates testing without JUnit framework.
 */
public class TestRunner {
    
    private static int totalTests = 0;
    private static int passedTests = 0;
    private static int failedTests = 0;
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║          MEDITRACK TEST SUITE                         ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
        
        // Reset ID generators for consistent testing
        IdGenerator.resetCounters();
        
        // Run all tests
        testValidators();
        testDateUtil();
        testIdGenerator();
        testAIHelper();
        testDoctorService();
        testPatientService();
        testAppointmentService();
        testEntityCloning();
        testImmutability();
        
        // Print summary
        printTestSummary();
    }
    
    private static void testValidators() {
        System.out.println("\n=== Testing Validators ===\n");
        
        // Test valid name
        runTest("Valid Name Test", () -> {
            Validator.isValidName("John Doe");
            return true;
        });
        
        // Test invalid name
        runTest("Invalid Name Test (empty)", () -> {
            try {
                Validator.isValidName("");
                return false; // Should have thrown exception
            } catch (InvalidDataException e) {
                return true; // Expected exception
            }
        });
        
        // Test valid email
        runTest("Valid Email Test", () -> {
            Validator.isValidEmail("test@example.com");
            return true;
        });
        
        // Test invalid email
        runTest("Invalid Email Test", () -> {
            try {
                Validator.isValidEmail("invalid-email");
                return false;
            } catch (InvalidDataException e) {
                return true;
            }
        });
        
        // Test valid phone
        runTest("Valid Phone Test", () -> {
            Validator.isValidPhoneNumber("9876543210");
            return true;
        });
        
        // Test invalid phone
        runTest("Invalid Phone Test", () -> {
            try {
                Validator.isValidPhoneNumber("123");
                return false;
            } catch (InvalidDataException e) {
                return true;
            }
        });
        
        // Test valid age
        runTest("Valid Age Test", () -> {
            Validator.isValidAge(25);
            return true;
        });
        
        // Test valid blood group
        runTest("Valid Blood Group Test", () -> {
            Validator.isValidBloodGroup("O+");
            return true;
        });
    }
    
    private static void testDateUtil() {
        System.out.println("\n=== Testing DateUtil ===\n");
        
        runTest("Format Date Test", () -> {
            String formatted = DateUtil.getCurrentDate();
            return formatted != null && !formatted.isEmpty();
        });
        
        runTest("Format DateTime Test", () -> {
            String formatted = DateUtil.getCurrentDateTime();
            return formatted != null && !formatted.isEmpty();
        });
        
        runTest("Future DateTime Check", () -> {
            LocalDateTime future = LocalDateTime.now().plusDays(1);
            return DateUtil.isFutureDateTime(future);
        });
        
        runTest("Past DateTime Check", () -> {
            LocalDateTime past = LocalDateTime.now().minusDays(1);
            return DateUtil.isPastDateTime(past);
        });
    }
    
    private static void testIdGenerator() {
        System.out.println("\n=== Testing ID Generator ===\n");
        
        runTest("Generate Doctor ID", () -> {
            String id = IdGenerator.generateDoctorId();
            return id != null && id.startsWith("DOC");
        });
        
        runTest("Generate Patient ID", () -> {
            String id = IdGenerator.generatePatientId();
            return id != null && id.startsWith("PAT");
        });
        
        runTest("Generate Appointment ID", () -> {
            String id = IdGenerator.generateAppointmentId();
            return id != null && id.startsWith("APT");
        });
        
        runTest("Generate Bill ID", () -> {
            String id = IdGenerator.generateBillId();
            return id != null && id.startsWith("BILL");
        });
        
        runTest("Unique ID Generation", () -> {
            String id1 = IdGenerator.generateDoctorId();
            String id2 = IdGenerator.generateDoctorId();
            return !id1.equals(id2);
        });
    }
    
    private static void testAIHelper() {
        System.out.println("\n=== Testing AI Helper ===\n");
        
        runTest("Suggest Diagnosis", () -> {
            String diagnosis = AIHelper.suggestDiagnosis("fever and cough");
            return diagnosis != null && !diagnosis.isEmpty();
        });
        
        runTest("Suggest Tests", () -> {
            String[] tests = AIHelper.suggestTests("chest pain");
            return tests != null && tests.length > 0;
        });
        
        runTest("Generate Health Score", () -> {
            int score = AIHelper.generateHealthScore(30, "healthy");
            return score >= 0 && score <= 100;
        });
        
        runTest("Suggest Priority", () -> {
            String priority = AIHelper.suggestPriority("chest pain", 65);
            return "HIGH".equals(priority);
        });
    }
    
    private static void testDoctorService() {
        System.out.println("\n=== Testing Doctor Service ===\n");
        
        DoctorService service = new DoctorService();
        String doctorId1 = null;
        String doctorId2 = null;
        
        runTest("Register Doctor", () -> {
            try {
                Doctor doctor = service.registerDoctor("Dr. Smith", 40, "M", 
                    "9876543210", "smith@test.com", "123 Street", 
                    "Cardiologist", "LIC123", 15, 1500.0);
                return doctor != null && doctor.getId() != null;
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        runTest("Get Doctor by ID", () -> {
            try {
                Doctor doctor = service.registerDoctor("Dr. Johnson", 35, "F", 
                    "9876543211", "johnson@test.com", "456 Avenue",
                    "Pediatrician", "LIC456", 10, 1000.0);
                String id = doctor.getId();
                Doctor retrieved = service.getDoctorById(id);
                return retrieved != null && retrieved.getId().equals(id);
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        runTest("Search Doctor by Name", () -> {
            List<Doctor> doctors = service.searchByName("Smith");
            return doctors != null && !doctors.isEmpty();
        });
        
        runTest("Get Total Doctors", () -> {
            int total = service.getTotalDoctors();
            return total > 0;
        });
        
        runTest("Toggle Doctor Availability", () -> {
            try {
                Doctor doctor = service.registerDoctor("Dr. Toggle", 45, "M", 
                    "9876543212", "toggle@test.com", "789 Street",
                    "Surgeon", "LIC789", 20, 2000.0);
                String id = doctor.getId();
                boolean toggled = service.toggleAvailability(id);
                return toggled;
            } catch (InvalidDataException e) {
                return false;
            }
        });
    }
    
    private static void testPatientService() {
        System.out.println("\n=== Testing Patient Service ===\n");
        
        PatientService service = new PatientService();
        
        runTest("Register Patient", () -> {
            try {
                Patient patient = service.registerPatient("John Doe", 30, "M",
                    "9123456789", "john@test.com", "789 Road",
                    "O+", "9123456788", "INS001");
                return patient != null && patient.getId() != null;
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        runTest("Get Patient by ID", () -> {
            try {
                Patient patient = service.registerPatient("Jane Smith", 25, "F",
                    "9123456790", "jane@test.com", "101 Plaza",
                    "A+", "9123456791", null);
                String id = patient.getId();
                Patient retrieved = service.getPatientById(id);
                return retrieved != null && retrieved.getId().equals(id);
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        runTest("Add Medical History", () -> {
            try {
                Patient patient = service.registerPatient("History Patient", 40, "M",
                    "9123456792", "history@test.com", "102 Road",
                    "B+", "9123456793", null);
                String id = patient.getId();
                boolean added = service.addMedicalHistory(id, "Diabetes checkup 2024");
                return added;
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        runTest("Add Allergy", () -> {
            try {
                Patient patient = service.registerPatient("Allergy Patient", 25, "F",
                    "9123456793", "allergy@test.com", "103 Road",
                    "AB+", "9123456794", null);
                String id = patient.getId();
                boolean added = service.addAllergy(id, "Pollen");
                return added;
            } catch (InvalidDataException e) {
                return false;
            }
        });
    }
    
    private static void testAppointmentService() {
        System.out.println("\n=== Testing Appointment Service ===\n");
        
        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService service = new AppointmentService(doctorService, patientService);
        
        runTest("Schedule Appointment", () -> {
            try {
                Doctor doctor = doctorService.registerDoctor("Dr. Test", 40, "M", "9999999999",
                    "test@test.com", "Test St", "General Physician", "TEST123", 10, 500.0);
                Patient patient = patientService.registerPatient("Test Patient", 30, "M", "9999999998",
                    "patient@test.com", "Patient St", "B+", "9999999997", null);
                
                LocalDateTime future = LocalDateTime.now().plusDays(1);
                Appointment apt = service.scheduleAppointment(patient.getId(), doctor.getId(),
                    future, "Headache");
                return apt != null && apt.getAppointmentId() != null;
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        runTest("Get Appointment by ID", () -> {
            try {
                Doctor doctor = doctorService.registerDoctor("Dr. Test2", 45, "F", "9999999989",
                    "test2@test.com", "Test St 2", "Cardiologist", "TEST456", 15, 1000.0);
                Patient patient = patientService.registerPatient("Test Patient 2", 35, "F", "9999999988",
                    "patient2@test.com", "Patient St 2", "A+", "9999999987", null);
                
                LocalDateTime future = LocalDateTime.now().plusDays(2);
                Appointment apt = service.scheduleAppointment(patient.getId(), doctor.getId(),
                    future, "Fever");
                String aptId = apt.getAppointmentId();
                
                Appointment retrieved = service.getAppointmentById(aptId);
                return retrieved != null && retrieved.getAppointmentId().equals(aptId);
            } catch (InvalidDataException | AppointmentNotFoundException e) {
                return false;
            }
        });
        
        runTest("Complete Appointment", () -> {
            try {
                Doctor doctor = doctorService.registerDoctor("Dr. Test3", 50, "M", "9999999979",
                    "test3@test.com", "Test St 3", "Pediatrician", "TEST789", 20, 800.0);
                Patient patient = patientService.registerPatient("Test Patient 3", 28, "M", "9999999978",
                    "patient3@test.com", "Patient St 3", "O+", "9999999977", null);
                
                LocalDateTime future = LocalDateTime.now().plusDays(3);
                Appointment apt = service.scheduleAppointment(patient.getId(), doctor.getId(),
                    future, "Cough");
                String aptId = apt.getAppointmentId();
                
                service.completeAppointment(aptId, "Migraine", "Rest and pain relievers");
                Appointment completed = service.getAppointmentById(aptId);
                return "COMPLETED".equals(completed.getStatus());
            } catch (InvalidDataException | AppointmentNotFoundException e) {
                return false;
            }
        });
        
        runTest("Get Scheduled Appointments", () -> {
            try {
                Doctor doctor = doctorService.registerDoctor("Dr. Test4", 55, "F", "9999999969",
                    "test4@test.com", "Test St 4", "Dermatologist", "TEST101", 12, 750.0);
                Patient patient = patientService.registerPatient("Test Patient 4", 32, "M", "9999999968",
                    "patient4@test.com", "Patient St 4", "B-", "9999999967", null);
                
                LocalDateTime future = LocalDateTime.now().plusDays(5);
                service.scheduleAppointment(patient.getId(), doctor.getId(), future, "Rash");
                
                List<Appointment> scheduled = service.getScheduledAppointments();
                return scheduled != null && !scheduled.isEmpty();
            } catch (Exception e) {
                return false;
            }
        });
    }
    
    static void testEntityCloning() {
        System.out.println("\n=== Testing Entity Cloning ===\n");
        
        runTest("Clone Doctor", () -> {
            try {
                Doctor original = new Doctor("D1", "Dr. Clone", 40, "M",
                    "1234567890", "clone@test.com", "Clone St",
                    "Surgeon", "CLONE123", 15, 2000.0);
                Doctor cloned = (Doctor) original.clone();
                return cloned != null && cloned != original && 
                       cloned.getName().equals(original.getName()) &&
                       cloned.getSpecialization().equals(original.getSpecialization());
            } catch (Exception e) {
                return false;
            }
        });
        
        runTest("Clone Patient", () -> {
            Patient original = new Patient("P1", "Patient Clone", 30, "F",
                "1234567891", "pclone@test.com", "PClone St",
                "AB+", "1234567892", null);
            Patient cloned = (Patient) original.clone();
            return cloned != null && cloned.getName().equals(original.getName());
        });
        
        runTest("Clone Appointment", () -> {
            Appointment original = new Appointment("A1", "P1", "D1",
                LocalDateTime.now(), "Test symptoms");
            Appointment cloned = original.clone();
            return cloned != null && cloned.getSymptoms().equals(original.getSymptoms());
        });
    }
    
    private static void testImmutability() {
        System.out.println("\n=== Testing Immutability ===\n");
        
        runTest("BillSummary Immutability", () -> {
            // BillSummary should be immutable (no setters)
            // This test just verifies we can create and read it
            Bill bill = new Bill("B1", "A1", "P1", 500.0, 0.18);
            var summary = bill.generateSummary();
            return summary != null && 
                   summary.getBillId().equals("B1") &&
                   summary.getTotalAmount() > 0;
        });
    }
    
    private static void runTest(String testName, TestCase test) {
        totalTests++;
        try {
            boolean passed = test.run();
            if (passed) {
                passedTests++;
                System.out.println("✓ PASS: " + testName);
            } else {
                failedTests++;
                System.out.println("✗ FAIL: " + testName);
            }
        } catch (Exception e) {
            failedTests++;
            System.out.println("✗ FAIL: " + testName + " - Exception: " + e.getMessage());
        }
    }
    
    private static void printTestSummary() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    TEST SUMMARY");
        System.out.println("=".repeat(60));
        System.out.println("Total Tests:  " + totalTests);
        System.out.println("Passed:       " + passedTests + " ✓");
        System.out.println("Failed:       " + failedTests + " ✗");
        System.out.println("Success Rate: " + 
            String.format("%.2f%%", (passedTests * 100.0 / totalTests)));
        System.out.println("=".repeat(60));
        
        if (failedTests == 0) {
            System.out.println("\n🎉 All tests passed! System is working correctly.");
        } else {
            System.out.println("\n⚠️  Some tests failed. Please review the failures above.");
        }
    }
    
    @FunctionalInterface
    interface TestCase {
        boolean run() throws Exception;
    }
}
