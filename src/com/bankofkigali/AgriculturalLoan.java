package com.bankofkigali;

public class AgriculturalLoan extends LoanManager {

    // ── Specific Attribute ───────────────────────────────────────────────────
    private double farmSize; // hectares

    // ── Default Constructor ──────────────────────────────────────────────────
    public AgriculturalLoan() {
        super();
        this.farmSize = 0.0;
    }

    // ── Parameterized Constructor ────────────────────────────────────────────
    public AgriculturalLoan(String loanId, double loanAmount, double interestRate,
                            int loanDuration, String officerName, String branchLocation,
                            double farmSize) {
        super(loanId, "AGRICULTURAL", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.farmSize = farmSize;
    }

    // ── Getter / Setter ──────────────────────────────────────────────────────
    public double getFarmSize()             { return farmSize; }
    public void   setFarmSize(double size)  { this.farmSize = size; }

    // ── Overridden Methods (3+) ──────────────────────────────────────────────

    @Override
    public boolean checkEligibility(double monthlyIncome) {
        // Farm must be at least 0.5 hectares; income >= 2x EMI
        return farmSize >= 0.5
            && monthlyIncome >= calculateMonthlyInstallment() * 2;
    }

    @Override
    public double calculateInterest() {
        // Government subsidy: 30% reduction on interest
        return (getLoanAmount() * (getInterestRate() * 0.70) * getLoanDuration()) / (100.0 * 12);
    }

    @Override
    public void approveLoan() {
        super.approveLoan();
        System.out.printf("  [Agri Loan] Approved for %.2f hectares farm.%n", farmSize);
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport()
            + String.format("\n  [Agricultural Loan] Farm Size: %.2f hectares", farmSize);
    }

    @Override
    public String toString() {
        return super.toString()
            + String.format("\n  [Agricultural Loan] Farm Size: %.2f hectares", farmSize);
    }
}
