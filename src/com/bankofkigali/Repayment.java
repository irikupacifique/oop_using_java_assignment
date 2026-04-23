
package com.bankofkigali;

public class Repayment {
    private String      paymentId;
    private LoanManager loan;
    private double      amountPaid;
    private String      paymentDate;
    private double      remainingBalance;
    public Repayment() {
        this.paymentId        = "UNKNOWN";
        this.loan             = null;
        this.amountPaid       = 0.0;
        this.paymentDate      = "N/A";
        this.remainingBalance = 0.0;
    }
    public Repayment(String paymentId, LoanManager loan,
                     double amountPaid, String paymentDate) {
        this.paymentId        = paymentId;
        this.loan             = loan;
        this.amountPaid       = amountPaid;
        this.paymentDate      = paymentDate;
        this.remainingBalance = loan.calculateRemainingBalance();
    }
    public String      getPaymentId()        { return paymentId; }
    public LoanManager getLoan()             { return loan; }
    public double      getAmountPaid()       { return amountPaid; }
    public String      getPaymentDate()      { return paymentDate; }
    public double      getRemainingBalance() { return remainingBalance; }
    public void setPaymentId(String paymentId)       { this.paymentId = paymentId; }
    public void setLoan(LoanManager loan)            { this.loan = loan; }
    public void setAmountPaid(double amountPaid)     { this.amountPaid = amountPaid; }
    public void setPaymentDate(String paymentDate)   { this.paymentDate = paymentDate; }
    public void setRemainingBalance(double balance)  { this.remainingBalance = balance; }
    public void updateRemainingBalance(double newPayment) {
        this.remainingBalance -= newPayment;
        if (this.remainingBalance < 0) this.remainingBalance = 0;
    }
    @Override
    public String toString() {
        return String.format(
            "\n+-----------------------------------------------+\n" +
            "|            REPAYMENT RECORD                   |\n" +
            "+-----------------------------------------------+\n" +
            "| Payment ID    : %-29s|\n" +
            "| Loan ID       : %-29s|\n" +
            "| Amount Paid   : RWF %-25.2f|\n" +
            "| Payment Date  : %-29s|\n" +
            "| Remaining Bal : RWF %-25.2f|\n" +
            "+-----------------------------------------------+",
            paymentId,
            (loan != null ? loan.getLoanId() : "N/A"),
            amountPaid,
            paymentDate,
            remainingBalance
        );
    }
}
