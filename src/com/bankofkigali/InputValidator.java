package com.bankofkigali;

import java.util.Arrays;
import java.util.List;

public class InputValidator {

    public static boolean isNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            System.out.println("  [ERROR] " + fieldName + " cannot be empty. Please try again.");
            return false;
        }
        return true;
    }
    public static double validatePositiveDouble(String value, String fieldName) {
        if (!isNotEmpty(value, fieldName)) return -1;
        try {
            double d = Double.parseDouble(value.trim());
            if (d <= 0) {
                System.out.println("  [ERROR] " + fieldName + " must be greater than zero. Got: " + d);
                return -1;
            }
            return d;
        } catch (NumberFormatException e) {
            System.out.println("  [ERROR] " + fieldName + " must be a valid number (e.g. 50000). Got: '" + value.trim() + "'");
            return -1;
        }
    }
    public static int validatePositiveInt(String value, String fieldName) {
        if (!isNotEmpty(value, fieldName)) return -1;
        try {
            int i = Integer.parseInt(value.trim());
            if (i <= 0) {
                System.out.println("  [ERROR] " + fieldName + " must be a positive whole number. Got: " + i);
                return -1;
            }
            return i;
        } catch (NumberFormatException e) {
            System.out.println("  [ERROR] " + fieldName + " must be a whole number (e.g. 12). Got: '" + value.trim() + "'");
            return -1;
        }
    }
    public static double validateInterestRate(String value) {
        double rate = validatePositiveDouble(value, "Interest Rate");
        if (rate < 0) return -1;
        if (rate > 100) {
            System.out.println("  [ERROR] Interest rate cannot exceed 100%. Got: " + rate);
            return -1;
        }
        if (rate < 0.1) {
            System.out.println("  [ERROR] Interest rate must be at least 0.1%. Got: " + rate);
            return -1;
        }
        return rate;
    }
    public static boolean validatePhoneNumber(String phone) {
        if (!isNotEmpty(phone, "Phone Number")) return false;
        String clean = phone.trim();
        if (!clean.matches("(07\\d{8}|\\+2507\\d{8})")) {
            System.out.println("  [ERROR] Invalid phone number format.");
            System.out.println("          Expected: 07XXXXXXXX or +2507XXXXXXXX. Got: '" + clean + "'");
            return false;
        }
        return true;
    }
    public static boolean validateNationalId(String nid) {
        if (!isNotEmpty(nid, "National ID")) return false;
        String clean = nid.trim();
        if (!clean.matches("\\d{16}")) {
            System.out.println("  [ERROR] National ID must be exactly 16 digits.");
            System.out.println("          Got: '" + clean + "' (" + clean.length() + " characters)");
            return false;
        }
        return true;
    }
    public static boolean validateLoanId(String loanId) {
        if (!isNotEmpty(loanId, "Loan ID")) return false;
        String clean = loanId.trim();
        if (!clean.matches("[A-Za-z]{2}-\\d{4}")) {
            System.out.println("  [ERROR] Loan ID must follow the format: XX-0000 (e.g. LN-0001).");
            System.out.println("          Got: '" + clean + "'");
            return false;
        }
        return true;
    }
    public static double validateLoanAmount(String value) {
        double amount = validatePositiveDouble(value, "Loan Amount");
        if (amount < 0) return -1;
        if (amount > 500_000_000) {
            System.out.println("  [ERROR] Loan amount exceeds the maximum allowed (RWF 500,000,000).");
            System.out.println("          Got: RWF " + amount);
            return -1;
        }
        return amount;
    }
    public static String validateLoanType(String value) {
        if (!isNotEmpty(value, "Loan Type")) return null;
        String upper = value.trim().toUpperCase();
        List<String> valid = Arrays.asList(
            "PERSONAL", "HOME", "CAR", "BUSINESS", "STUDENT", "AGRICULTURAL"
        );
        if (!valid.contains(upper)) {
            System.out.println("  [ERROR] '" + value.trim() + "' is not a valid loan type.");
            System.out.println("          Valid types: PERSONAL, HOME, CAR, BUSINESS, STUDENT, AGRICULTURAL");
            return null;
        }
        return upper;
    }
}
