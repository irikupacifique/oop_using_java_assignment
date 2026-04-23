package com.bankofkigali;

public interface Payable {
    void processPayment(double amount);
    double calculateRemainingBalance();
    String generatePaymentReceipt(double amount);
}
