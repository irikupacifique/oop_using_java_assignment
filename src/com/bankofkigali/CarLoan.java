package com.bankofkigali;

public class CarLoan extends LoanManager {

    private String vehicleModel;


    public CarLoan() {
        super();
        this.vehicleModel = "UNKNOWN";
    }
    public CarLoan(String loanId, double loanAmount, double interestRate,
                   int loanDuration, String officerName, String branchLocation,
                   String vehicleModel) {
        super(loanId, "CAR", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.vehicleModel = vehicleModel;
    }

    public String getVehicleModel()             { return vehicleModel; }
    public void   setVehicleModel(String model) { this.vehicleModel = model; }


    @Override
    public boolean checkEligibility(double monthlyIncome) {
        return monthlyIncome >= calculateMonthlyInstallment() * 3.5
            && getLoanAmount() <= 20_000_000;
    }

    @Override
    public void approveLoan() {
        super.approveLoan();
        System.out.println("  [Car Loan] Vehicle registered: " + vehicleModel);
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport()
            + "\n  [Car Loan] Vehicle Model: " + vehicleModel;
    }

    @Override
    public String toString() {
        return super.toString()
            + "\n  [Car Loan] Vehicle Model: " + vehicleModel;
    }
}
