package com.bankofkigali;

public class HomeLoan extends LoanManager {

    private double propertyValue;

    public HomeLoan() {
        super();
        this.propertyValue = 0.0;
    }

    public HomeLoan(String loanId, double loanAmount, double interestRate,
                    int loanDuration, String officerName, String branchLocation,
                    double propertyValue) {
        super(loanId, "HOME", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.propertyValue = propertyValue;
    }

    public double getPropertyValue()             { return propertyValue; }
    public void   setPropertyValue(double value) { this.propertyValue = value; }


    @Override
    public boolean checkEligibility(double monthlyIncome) {
        // Loan-to-Value must not exceed 80%; income >= 3x EMI
        boolean ltv = getLoanAmount() <= propertyValue * 0.80;
        boolean dsr = monthlyIncome >= calculateMonthlyInstallment() * 3;
        return ltv && dsr;
    }

    @Override
    public double calculateInterest() {
        double r = getInterestRate() / 100.0 / 12.0;
        int    n = getLoanDuration();
        return getLoanAmount() * (Math.pow(1 + r, n) - 1);
    }

    @Override
    public String generateLoanReport() {
        double ltv = propertyValue > 0 ? (getLoanAmount() / propertyValue) * 100 : 0;
        return super.generateLoanReport()
            + String.format("\n  [Home Loan] Property Value: RWF %.2f | LTV: %.1f%%",
                            propertyValue, ltv);
    }

    @Override
    public String toString() {
        return super.toString()
            + String.format("\n  [Home Loan] Property Value: RWF %.2f", propertyValue);
    }
}
