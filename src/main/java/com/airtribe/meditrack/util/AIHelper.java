package com.airtribe.meditrack.util;

import java.util.Random;

/**
 * AIHelper utility for generating AI-powered suggestions (simulated).
 * This is an optional bonus feature demonstrating advanced capabilities.
 */
public final class AIHelper {
    
    private static final Random random = new Random();
    
    // Prevent instantiation
    private AIHelper() {
        throw new AssertionError("Cannot instantiate AIHelper class");
    }
    
    /**
     * Suggest diagnosis based on symptoms (simulated AI).
     */
    public static String suggestDiagnosis(String symptoms) {
        if (symptoms == null || symptoms.trim().isEmpty()) {
            return "Insufficient information for diagnosis";
        }
        
        String lowerSymptoms = symptoms.toLowerCase();
        
        if (lowerSymptoms.contains("fever") && lowerSymptoms.contains("cough")) {
            return "Possible respiratory infection - recommend throat examination";
        } else if (lowerSymptoms.contains("headache") && lowerSymptoms.contains("nausea")) {
            return "Possible migraine or tension headache - recommend neurological check";
        } else if (lowerSymptoms.contains("chest pain")) {
            return "Urgent: Possible cardiac issue - immediate ECG recommended";
        } else if (lowerSymptoms.contains("stomach") || lowerSymptoms.contains("abdomen")) {
            return "Possible gastrointestinal issue - recommend dietary review";
        } else {
            return "General consultation recommended for thorough examination";
        }
    }
    
    /**
     * Suggest tests based on symptoms.
     */
    public static String[] suggestTests(String symptoms) {
        if (symptoms == null || symptoms.trim().isEmpty()) {
            return new String[]{"General checkup"};
        }
        
        String lowerSymptoms = symptoms.toLowerCase();
        
        if (lowerSymptoms.contains("fever")) {
            return new String[]{"CBC", "Blood Culture", "Urine Test"};
        } else if (lowerSymptoms.contains("chest pain")) {
            return new String[]{"ECG", "Chest X-Ray", "Cardiac Enzymes"};
        } else if (lowerSymptoms.contains("diabetes") || lowerSymptoms.contains("sugar")) {
            return new String[]{"Blood Sugar", "HbA1c", "Lipid Profile"};
        } else {
            return new String[]{"Basic Health Panel", "Blood Pressure Check"};
        }
    }
    
    /**
     * Generate patient health score (0-100).
     */
    public static int generateHealthScore(int age, String medicalHistory) {
        int baseScore = 100;
        
        // Age factor
        if (age > 60) baseScore -= 15;
        else if (age > 40) baseScore -= 10;
        else if (age > 25) baseScore -= 5;
        
        // Medical history factor
        if (medicalHistory != null && !medicalHistory.isEmpty()) {
            baseScore -= 10;
        }
        
        // Add some randomness
        baseScore += random.nextInt(10) - 5;
        
        return Math.max(0, Math.min(100, baseScore));
    }
    
    /**
     * Suggest appointment priority (HIGH, MEDIUM, LOW).
     */
    public static String suggestPriority(String symptoms, int age) {
        if (symptoms == null || symptoms.trim().isEmpty()) {
            return "MEDIUM";
        }
        
        String lowerSymptoms = symptoms.toLowerCase();
        
        if (lowerSymptoms.contains("chest pain") || 
            lowerSymptoms.contains("breathing") || 
            lowerSymptoms.contains("severe")) {
            return "HIGH";
        } else if (age > 65 || lowerSymptoms.contains("fever")) {
            return "MEDIUM";
        } else {
            return "LOW";
        }
    }
}
