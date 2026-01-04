package com.airtribe.meditrack.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * CSVUtil for handling CSV file operations.
 * Demonstrates file I/O and data serialization.
 */
public final class CSVUtil {
    
    private static final String CSV_DELIMITER = ",";
    
    // Prevent instantiation
    private CSVUtil() {
        throw new AssertionError("Cannot instantiate CSVUtil class");
    }
    
    /**
     * Write data to CSV file.
     */
    public static void writeToCSV(String filePath, List<String[]> data) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String[] row : data) {
                writer.write(String.join(CSV_DELIMITER, row));
                writer.newLine();
            }
        }
    }
    
    /**
     * Append data to CSV file.
     */
    public static void appendToCSV(String filePath, String[] data) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(String.join(CSV_DELIMITER, data));
            writer.newLine();
        }
    }
    
    /**
     * Read data from CSV file.
     */
    public static List<String[]> readFromCSV(String filePath) throws IOException {
        List<String[]> data = new ArrayList<>();
        File file = new File(filePath);
        
        if (!file.exists()) {
            return data; // Return empty list if file doesn't exist
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(CSV_DELIMITER);
                data.add(values);
            }
        }
        return data;
    }
    
    /**
     * Check if CSV file exists.
     */
    public static boolean fileExists(String filePath) {
        return new File(filePath).exists();
    }
    
    /**
     * Create file if it doesn't exist.
     */
    public static void createFileIfNotExists(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
    }
    
    /**
     * Escape CSV special characters.
     */
    public static String escapeCSV(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(CSV_DELIMITER) || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
