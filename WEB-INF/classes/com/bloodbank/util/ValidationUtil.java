package com.bloodbank.util;

import java.util.regex.Pattern;

/**
 * Utility class for validating user input
 */
public class ValidationUtil {
    
    private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final String PHONE_PATTERN = "^\\+?[0-9]{10,15}$";
    
    /**
     * Validates that a string is not null or empty
     * 
     * @param str The string to validate
     * @return true if the string is not null or empty, false otherwise
     */
    public static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    /**
     * Validates that a string is a valid email address
     * 
     * @param email The email address to validate
     * @return true if the email is valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (!isNotEmpty(email)) {
            return false;
        }
        return Pattern.compile(EMAIL_PATTERN).matcher(email).matches();
    }
    
    /**
     * Validates that a string is a valid phone number
     * 
     * @param phone The phone number to validate
     * @return true if the phone number is valid, false otherwise
     */
    public static boolean isValidPhone(String phone) {
        if (!isNotEmpty(phone)) {
            return false;
        }
        return Pattern.compile(PHONE_PATTERN).matcher(phone).matches();
    }
    
    /**
     * Validates that an age is valid (between min and max)
     * 
     * @param age The age to validate
     * @param min The minimum valid age
     * @param max The maximum valid age
     * @return true if the age is valid, false otherwise
     */
    public static boolean isValidAge(int age, int min, int max) {
        return age >= min && age <= max;
    }
    
    /**
     * Sanitizes a string by removing HTML and script tags
     * 
     * @param input The string to sanitize
     * @return The sanitized string
     */
    public static String sanitizeInput(String input) {
        if (input == null) {
            return null;
        }
        // Remove HTML and script tags
        String sanitized = input.replaceAll("<[^>]*>", "");
        return sanitized;
    }
}