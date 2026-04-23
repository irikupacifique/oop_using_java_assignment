package com.bankofkigali;

public class PersonalLoan extends LoanManager {
    private String purpose;
    public PersonalLoan() {
        super();
        this.purpose = "GENERAL";
    }
    public PersonalLoan(String loanId, double loanAmount, double interestRate,
                        int loanDuration, String officerName, String branchLocation,
                        String purpose) {
        super(loanId, "PERSONAL", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.purpose = purpose;
    }

    public String getPurpose()          { return purpose; }
    public void   setPurpose(String p)  { this.purpose = p; }
    @Override
    public boolean checkEligibility(double monthlyIncome) {
        // Personal loans require income >= 4x monthly installment
        return monthlyIncome >= calculateMonthlyInstallment() * 4
            && getLoanAmount() <= 5_000_000;
    }

    @Override
    public boolean validateLoanDetails() {
        return super.validateLoanDetails()
            && getLoanAmount() <= 5_000_000
            && purpose != null
            && !purpose.isBlank();
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport()
            + "\n  [Personal Loan] Purpose: " + purpose;
    }

    @Override
    public String toString() {
        return super.toString()
            + "\n  [Personal Loan] Purpose: " + purpose;
    }
}
