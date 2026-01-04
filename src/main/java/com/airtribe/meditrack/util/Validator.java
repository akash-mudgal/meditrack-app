package com.airtribe.meditrack.util;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.exception.InvalidDataException;

import java.util.regex.Pattern;

/**
 * Validator utility class for input validation.
 * Demonstrates static utility methods and validation patterns.
 */
public final class Validator {
    
    // Prevent instantiation
    private Validator() {
        throw new AssertionError("Cannot instantiate Validator class");
    }
    
    /**
     * Validate name.
     */
    public static boolean isValidName(String name) throws InvalidDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidDataException("Name cannot be null or empty");
        }
        if (name.length() < Constants.MIN_NAME_LENGTH || name.length() > Constants.MAX_NAME_LENGTH) {
            throw new InvalidDataException("Name must be between " + Constants.MIN_NAME_LENGTH + 
                                          " and " + Constants.MAX_NAME_LENGTH + " characters");
        }
        return true;
    }
    
    /**
     * Validate email.
     */
    public static boolean isValidEmail(String email) throws InvalidDataException {
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidDataException("Email cannot be null or empty");
        }
        if (!Pattern.matches(Constants.EMAIL_REGEX, email)) {
            throw new InvalidDataException("Invalid email format");
        }
        return true;
    }
    
    /**
     * Validate phone number.
     */
    public static boolean isValidPhoneNumber(String phoneNumber) throws InvalidDataException {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new InvalidDataException("Phone number cannot be null or empty");
        }
        if (!Pattern.matches(Constants.PHONE_REGEX, phoneNumber)) {
            throw new InvalidDataException("Phone number must be exactly 10 digits");
        }
        return true;
    }
    
    /**
     * Validate age.
     */
    public static boolean isValidAge(int age) throws InvalidDataException {
        if (age < 0 || age > 150) {
            throw new InvalidDataException("Age must be between 0 and 150");
        }
        return true;
    }
    
    /**
     * Validate consultation fee.
     */
    public static boolean isValidFee(double fee) throws InvalidDataException {
        if (fee < 0) {
            throw new InvalidDataException("Fee cannot be negative");
        }
        return true;
    }
    
    /**
     * Validate blood group.
     */
    public static boolean isValidBloodGroup(String bloodGroup) throws InvalidDataException {
        if (bloodGroup == null || bloodGroup.trim().isEmpty()) {
            throw new InvalidDataException("Blood group cannot be null or empty");
        }
        String[] validGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        for (String group : validGroups) {
            if (group.equalsIgnoreCase(bloodGroup.trim())) {
                return true;
            }
        }
        throw new InvalidDataException("Invalid blood group");
    }
    
    /**
     * Validate gender.
     */
    public static boolean isValidGender(String gender) throws InvalidDataException {
        if (gender == null || gender.trim().isEmpty()) {
            throw new InvalidDataException("Gender cannot be null or empty");
        }
        String normalizedGender = gender.trim().toUpperCase();
        if (!normalizedGender.equals("M") && !normalizedGender.equals("F") && 
            !normalizedGender.equals("MALE") && !normalizedGender.equals("FEMALE") &&
            !normalizedGender.equals("OTHER")) {
            throw new InvalidDataException("Gender must be M/F/Male/Female/Other");
        }
        return true;
    }
    
    /**
     * Validate non-null and non-empty string.
     */
    public static boolean isNonEmpty(String value, String fieldName) throws InvalidDataException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidDataException(fieldName + " cannot be null or empty");
        }
        return true;
    }
}
