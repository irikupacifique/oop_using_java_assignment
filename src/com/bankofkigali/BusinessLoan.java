package com.bankofkigali;

public class BusinessLoan extends LoanManager {

    // ── Specific Attribute ───────────────────────────────────────────────────
    private String collateralType;

    // ── Default Constructor ──────────────────────────────────────────────────
    public BusinessLoan() {
        super();
        this.collateralType = "NONE";
    }

    // ── Parameterized Constructor ────────────────────────────────────────────
    public BusinessLoan(String loanId, double loanAmount, double interestRate,
                        int loanDuration, String officerName, String branchLocation,
                        String collateralType) {
        super(loanId, "BUSINESS", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.collateralType = collateralType;
    }

    // ── Getter / Setter ──────────────────────────────────────────────────────
    public String getCollateralType()              { return collateralType; }
    public void   setCollateralType(String colType){ this.collateralType = colType; }

    // ── Overridden Methods (3+) ──────────────────────────────────────────────

    @Override
    public boolean checkEligibility(double monthlyIncome) {
        // Must have collateral; income >= 2.5x EMI
        return !collateralType.equalsIgnoreCase("NONE")
            && monthlyIncome >= calculateMonthlyInstallment() * 2.5;
    }

    @Override
    public double calculateInterest() {
        // 1.5% rate discount if collateral is provided
        double rate = getInterestRate();
        if (!collateralType.equalsIgnoreCase("NONE")) {
            rate = Math.max(rate - 1.5, 0.1);
        }
        return (getLoanAmount() * rate * getLoanDuration()) / (100.0 * 12);
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport()
            + "\n  [Business Loan] Collateral: " + collateralType;
    }

    @Override
    public String toString() {
        return super.toString()
            + "\n  [Business Loan] Collateral: " + collateralType;
    }
}
