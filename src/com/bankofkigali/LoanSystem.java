package com.bankofkigali;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class LoanSystem {

    private static final Scanner scanner        = new Scanner(System.in);
    private static final Set<String> usedLoanIds     = new HashSet<>();
    private static final Set<String> usedCustomerIds = new HashSet<>();
    public static void main(String[] args) {

        printBanner();
        printSectionHeader("STEP 1: CUSTOMER REGISTRATION");

        String customerId = promptUniqueId("  Enter Customer ID (e.g. CUST-001): ",
                usedCustomerIds, "Customer ID");
        String customerName = promptNonEmpty("  Enter Customer Full Name           : ", "Name");
        String nationalId = promptNationalId();
        String phoneNumber = promptPhone();

        Customer customer = new Customer(customerId, customerName, nationalId, phoneNumber);
        System.out.println("\n  Customer registered successfully!");
        System.out.println(customer);

        double monthlyIncome = promptPositiveDouble(
                "  Enter Customer Monthly Income (RWF): ", "Monthly Income");
        printSectionHeader("STEP 2: LOAN APPLICATION");

        String loanType = promptLoanType();
        String loanId = promptLoanId();
        double loanAmount = promptLoanAmount();
        double interestRate = promptInterestRate();
        int loanDuration = promptPositiveInt(
                "  Enter Loan Duration (months)         : ", "Loan Duration");
        String officerName = promptNonEmpty(
                "  Enter Loan Officer Name              : ", "Officer Name");
        String branchLoc = promptNonEmpty(
                "  Enter Branch Location                : ", "Branch Location");
        String specificAttr = promptSpecificAttribute(loanType);

        LoanManager loan = LoanFactory.createLoan(
                loanType, loanId, loanAmount, interestRate,
                loanDuration, officerName, branchLoc, specificAttr);
        printSectionHeader("STEP 3: LOAN VALIDATION & ELIGIBILITY");

        if (!loan.validateLoanDetails()) {
            System.out.println("  [X] Loan validation failed. Please review the entered details.");
            return;
        }
        System.out.println("  [OK] Loan details are valid.");
        boolean eligible = loan.checkEligibility(monthlyIncome);
        if (eligible) {
            System.out.println("  [OK] Customer is ELIGIBLE for this loan.");
            loan.approveLoan();
        } else {
            System.out.println("  [X] Customer does NOT meet the eligibility criteria.");
            loan.rejectLoan("Insufficient monthly income or eligibility criteria not met.");
            System.out.println(loan.generateLoanReport());
            System.out.println("\n  Please re-apply when your financial situation improves.");
            return;
        }
        printSectionHeader("LOAN SUMMARY");
        System.out.println(loan.generateLoanReport());
        System.out.printf("%n  Calculated Interest     : RWF %,.2f%n", loan.calculateInterest());
        System.out.printf("  Monthly Installment     : RWF %,.2f%n", loan.calculateMonthlyInstallment());
        System.out.printf("  Total Repayment Amount  : RWF %,.2f%n", loan.calculateTotalRepayment());
        printSectionHeader("STEP 4: PAYMENT PROCESSING");

        System.out.printf("  Suggested monthly payment: RWF %,.2f%n%n", loan.calculateMonthlyInstallment());
        double paymentAmount = promptPositiveDouble(
                "  Enter Payment Amount (RWF): ", "Payment Amount");
        loan.processPayment(paymentAmount);

        String paymentId = "PAY-" + String.format("%04d", (int) (Math.random() * 9000) + 1000);
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Repayment repayment = new Repayment(paymentId, loan, paymentAmount, today);

        System.out.println(loan.generatePaymentReceipt(paymentAmount));
        System.out.println(repayment);
        printSectionHeader("FINAL SUMMARY");
        System.out.println(customer);
        System.out.println(loan);
        System.out.printf("%n  Remaining Balance : RWF %,.2f%n", loan.calculateRemainingBalance());
        System.out.println("\n  Thank you for banking with Bank of Kigali!");
        System.out.println("  ================================================\n");
    }
    private static void printBanner() {
        System.out.println("\n+================================================+");
        System.out.println("|     BANK OF KIGALI - LOAN MANAGEMENT SYSTEM    |");
        System.out.println("|          Secure  |  Reliable  |  Accessible     |");
        System.out.println("+================================================+");
    }

    private static void printSectionHeader(String title) {
        System.out.println("\n================================================");
        System.out.println("  " + title);
        System.out.println("================================================");
    }
    private static String promptNonEmpty(String prompt, String fieldName) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (InputValidator.isNotEmpty(value, fieldName)) return value;
        }
    }

    private static String promptUniqueId(String prompt, Set<String> used, String fieldName) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!InputValidator.isNotEmpty(value, fieldName)) continue;
            if (used.contains(value.toUpperCase())) {
                System.out.println("  [ERROR] " + fieldName + " '" + value
                        + "' already exists. Please use a unique ID.");
                continue;
            }
            used.add(value.toUpperCase());
            return value;
        }
    }
    private static double promptPositiveDouble(String prompt, String fieldName) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            double val   = InputValidator.validatePositiveDouble(input, fieldName);
            if (val > 0) return val;
        }
    }
    private static int promptPositiveInt(String prompt, String fieldName) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            int val      = InputValidator.validatePositiveInt(input, fieldName);
            if (val > 0) return val;
        }
    }
    private static String promptPhone() {
        while (true) {
            System.out.print("  Enter Phone Number (07XXXXXXXX)              : ");
            String value = scanner.nextLine().trim();
            if (InputValidator.validatePhoneNumber(value)) return value;
        }
    }
    private static String promptNationalId() {
        while (true) {
            System.out.print("  Enter National ID (16 digits)                : ");
            String value = scanner.nextLine().trim();
            if (InputValidator.validateNationalId(value)) return value;
        }
    }
    private static String promptLoanType() {
        System.out.println("  Available Loan Types:");
        System.out.println("    1. PERSONAL   2. HOME   3. CAR");
        System.out.println("    4. BUSINESS   5. STUDENT   6. AGRICULTURAL");
        while (true) {
            System.out.print("  Enter Loan Type                               : ");
            String value     = scanner.nextLine();
            String validated = InputValidator.validateLoanType(value);
            if (validated != null) return validated;
        }
    }
    private static String promptLoanId() {
        while (true) {
            System.out.print("  Enter Loan ID (format: LN-0001)               : ");
            String value = scanner.nextLine().trim().toUpperCase();
            if (!InputValidator.validateLoanId(value)) continue;
            if (usedLoanIds.contains(value)) {
                System.out.println("  [ERROR] Loan ID '" + value
                        + "' already exists. Use a unique Loan ID.");
                continue;
            }
            usedLoanIds.add(value);
            return value;
        }
    }
    private static double promptLoanAmount() {
        while (true) {
            System.out.print("  Enter Loan Amount (RWF)                       : ");
            String input = scanner.nextLine();
            double val   = InputValidator.validateLoanAmount(input);
            if (val > 0) return val;
        }
    }
    private static double promptInterestRate() {
        while (true) {
            System.out.print("  Enter Annual Interest Rate (%)                : ");
            String input = scanner.nextLine();
            double val   = InputValidator.validateInterestRate(input);
            if (val > 0) return val;
        }
    }
    private static String promptSpecificAttribute(String loanType) {
        switch (loanType) {
            case "PERSONAL":
                return promptNonEmpty(
                        "  Enter Loan Purpose (e.g. Medical, Travel) : ", "Purpose");
            case "HOME":
                return String.valueOf(promptPositiveDouble(
                        "  Enter Property Value (RWF)                : ", "Property Value"));
            case "CAR":
                return promptNonEmpty(
                        "  Enter Vehicle Model (e.g. Toyota RAV4)    : ", "Vehicle Model");
            case "BUSINESS":
                return promptNonEmpty(
                        "  Enter Collateral Type (e.g. Land Title)   : ", "Collateral Type");
            case "STUDENT":
                return promptNonEmpty(
                        "  Enter University Name                      : ", "University Name");
            case "AGRICULTURAL":
                return String.valueOf(promptPositiveDouble(
                        "  Enter Farm Size (hectares)                 : ", "Farm Size"));
            default:
                return "N/A";
        }
    }
}
