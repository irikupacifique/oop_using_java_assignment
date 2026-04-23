package com.bankofkigali;
import java.time.LocalDate;

import java.time.format.DateTimeFormatter;

public class LoanManager extends Loan implements Payable {

    private String officerName;
    private String branchLocation;
    private double remainingBalance;

    public LoanManager() {
        super();
        this.officerName      = "UNASSIGNED";
        this.branchLocation   = "HEAD OFFICE";
        this.remainingBalance = 0.0;
    }
    public LoanManager(String loanId, String loanType, double loanAmount,
                       double interestRate, int loanDuration,
                       String officerName, String branchLocation) {
        super(loanId, loanType, loanAmount, interestRate, loanDuration);
        this.officerName      = officerName;
        this.branchLocation   = branchLocation;
        this.remainingBalance = 0.0;
    }
    public String getOfficerName()      { return officerName; }
    public String getBranchLocation()   { return branchLocation; }
    public double getRemainingBalance() { return remainingBalance; }
    public void setOfficerName(String officerName)       { this.officerName = officerName; }
    public void setBranchLocation(String branchLocation) { this.branchLocation = branchLocation; }
    public void setRemainingBalance(double balance)      { this.remainingBalance = balance; }
    @Override
    public double calculateInterest() {
        return (getLoanAmount() * getInterestRate() * getLoanDuration()) / (100.0 * 12);
    }

    @Override
    public double calculateMonthlyInstallment() {
        // Reducing balance (EMI) formula
        double r = getInterestRate() / 100.0 / 12.0;
        int    n = getLoanDuration();
        if (r == 0) return getLoanAmount() / n;
        return getLoanAmount() * r * Math.pow(1 + r, n) / (Math.pow(1 + r, n) - 1);
    }
    @Override
    public boolean checkEligibility(double monthlyIncome) {
        // Income must be at least 3x the monthly installment
        return monthlyIncome >= (calculateMonthlyInstallment() * 3);
    }

    @Override
    public void approveLoan() {
        setLoanStatus("APPROVED");
        this.remainingBalance = calculateTotalRepayment();
        System.out.println("\n  [OK] Loan " + getLoanId() + " has been APPROVED by " + officerName);
    }

    @Override
    public void rejectLoan(String reason) {
        setLoanStatus("REJECTED");
        System.out.println("\n  [X] Loan " + getLoanId() + " REJECTED. Reason: " + reason);
    }

    @Override
    public double calculateTotalRepayment() {
        return getLoanAmount() + calculateInterest();
    }

    @Override
    public String generateLoanReport() {
        return toString() + String.format(
            "\n| Officer       : %-29s|\n" +
            "| Branch        : %-29s|\n" +
            "| Total Repay   : RWF %-25.2f|\n" +
            "| Monthly EMI   : RWF %-25.2f|\n" +
            "| Remaining Bal : RWF %-25.2f|\n" +
            "+-----------------------------------------------+",
            officerName, branchLocation,
            calculateTotalRepayment(),
            calculateMonthlyInstallment(),
            remainingBalance
        );
    }
    @Override
    public boolean validateLoanDetails() {
        return getLoanAmount() > 0
            && getInterestRate() > 0
            && getInterestRate() <= 100
            && getLoanDuration() > 0
            && getLoanId() != null
            && !getLoanId().isBlank();
    }
    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Payment amount must be positive.");
            return;
        }
        remainingBalance -= amount;
        if (remainingBalance <= 0) {
            remainingBalance = 0;
            setLoanStatus("CLOSED");
            System.out.println("  [OK] Loan fully repaid! Status: CLOSED");
        } else {
            setLoanStatus("ACTIVE");
            System.out.printf("  [OK] Payment of RWF %.2f processed. Remaining balance: RWF %.2f%n",
                    amount, remainingBalance);
        }
    }

    @Override
    public double calculateRemainingBalance() {
        return remainingBalance;
    }

    @Override
    public String generatePaymentReceipt(double amount) {
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        return String.format(
            "\n+================================================+\n" +
            "|        BANK OF KIGALI - PAYMENT RECEIPT        |\n" +
            "+================================================+\n" +
            "| Loan ID       : %-29s|\n" +
            "| Amount Paid   : RWF %-25.2f|\n" +
            "| Remaining Bal : RWF %-25.2f|\n" +
            "| Payment Date  : %-29s|\n" +
            "| Loan Officer  : %-29s|\n" +
            "+================================================+",
            getLoanId(), amount, remainingBalance, date, officerName
        );
    }
    @Override
    public String toString() {
        return super.toString() + String.format(
            "\n| Officer       : %-29s|\n" +
            "| Branch        : %-29s|\n" +
            "+-----------------------------------------------+",
            officerName, branchLocation
        );
    }
}
