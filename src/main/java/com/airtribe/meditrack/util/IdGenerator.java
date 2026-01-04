package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicLong;

/**
 * IdGenerator utility class for generating unique IDs.
 * Demonstrates thread-safe ID generation using AtomicLong.
 */
public final class IdGenerator {
    
    private static final AtomicLong doctorCounter = new AtomicLong(1000);
    private static final AtomicLong patientCounter = new AtomicLong(2000);
    private static final AtomicLong appointmentCounter = new AtomicLong(3000);
    private static final AtomicLong billCounter = new AtomicLong(4000);
    
    // Prevent instantiation
    private IdGenerator() {
        throw new AssertionError("Cannot instantiate IdGenerator class");
    }
    
    /**
     * Generate unique doctor ID.
     */
    public static String generateDoctorId() {
        return "DOC" + doctorCounter.incrementAndGet();
    }
    
    /**
     * Generate unique patient ID.
     */
    public static String generatePatientId() {
        return "PAT" + patientCounter.incrementAndGet();
    }
    
    /**
     * Generate unique appointment ID.
     */
    public static String generateAppointmentId() {
        return "APT" + appointmentCounter.incrementAndGet();
    }
    
    /**
     * Generate unique bill ID.
     */
    public static String generateBillId() {
        return "BILL" + billCounter.incrementAndGet();
    }
    
    /**
     * Reset all counters (useful for testing).
     */
    public static void resetCounters() {
        doctorCounter.set(1000);
        patientCounter.set(2000);
        appointmentCounter.set(3000);
        billCounter.set(4000);
    }
}
