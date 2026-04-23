package com.bankofkigali;

public class StudentLoan extends LoanManager {

        private String universityName;
    public StudentLoan() {
        super();
        this.universityName = "UNKNOWN";
    }
    public StudentLoan(String loanId, double loanAmount, double interestRate,
                       int loanDuration, String officerName, String branchLocation,
                       String universityName) {
        super(loanId, "STUDENT", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.universityName = universityName;
    }
    public String getUniversityName()           { return universityName; }
    public void   setUniversityName(String name){ this.universityName = name; }
    @Override
    public boolean checkEligibility(double monthlyIncome) {
        // Lower income bar; max loan = 3 million RWF
        return monthlyIncome >= calculateMonthlyInstallment() * 2
            && getLoanAmount() <= 3_000_000;
    }
    @Override
    public double calculateInterest() {
        return (getLoanAmount() * (getInterestRate() / 2.0) * getLoanDuration()) / (100.0 * 12);
    }
    @Override
    public String generateLoanReport() {
        return super.generateLoanReport()
            + "\n  [Student Loan] University: " + universityName;
    }

    @Override
    public String toString() {
        return super.toString()
            + "\n  [Student Loan] University: " + universityName;
    }
}
