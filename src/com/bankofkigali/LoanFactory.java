package com.bankofkigali;

public class LoanFactory {

    /**
     * Factory Method — creates and returns the correct LoanManager subclass
     * based on the loanType string. The caller always holds a LoanManager
     * reference, demonstrating POLYMORPHISM at runtime.
     *
     * @param loanType         one of: PERSONAL, HOME, CAR, BUSINESS, STUDENT, AGRICULTURAL
     * @param loanId           unique loan identifier
     * @param loanAmount       principal amount in RWF
     * @param interestRate     annual interest rate (%)
     * @param loanDuration     loan term in months
     * @param officerName      assigned loan officer
     * @param branchLocation   bank branch
     * @param specificAttribute loan-type-specific value (purpose, propertyValue, etc.)
     * @return                 the appropriate LoanManager subclass instance
     */
    public static LoanManager createLoan(String loanType,
                                          String loanId,
                                          double loanAmount,
                                          double interestRate,
                                          int    loanDuration,
                                          String officerName,
                                          String branchLocation,
                                          String specificAttribute) {

        switch (loanType.toUpperCase()) {

            case "PERSONAL":
                return new PersonalLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName, branchLocation,
                        specificAttribute);

            case "HOME":
                double propertyValue;
                try {
                    propertyValue = Double.parseDouble(specificAttribute);
                } catch (NumberFormatException e) {
                    propertyValue = loanAmount * 1.25; // default LTV estimate
                }
                return new HomeLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName, branchLocation,
                        propertyValue);

            case "CAR":
                return new CarLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName, branchLocation,
                        specificAttribute);

            case "BUSINESS":
                return new BusinessLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName, branchLocation,
                        specificAttribute);

            case "STUDENT":
                return new StudentLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName, branchLocation,
                        specificAttribute);

            case "AGRICULTURAL":
                double farmSize;
                try {
                    farmSize = Double.parseDouble(specificAttribute);
                } catch (NumberFormatException e) {
                    farmSize = 1.0; // default farm size
                }
                return new AgriculturalLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName, branchLocation,
                        farmSize);

            default:
                System.out.println("  [FACTORY] Unknown type '" + loanType
                        + "'. Creating a base LoanManager.");
                return new LoanManager(loanId, loanType, loanAmount, interestRate,
                        loanDuration, officerName, branchLocation);
        }
    }
}
