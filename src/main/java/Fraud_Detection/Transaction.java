package Fraud_Detection;

import java.time.LocalDate;

public class Transaction {

    private int transactionId;
    private String policyNumber;
    private double amount;
    private LocalDate transactionDate;
    private boolean fraudulent;

    public Transaction(int transactionId, String policyNumber,
                       double amount, LocalDate transactionDate,
                       boolean fraudulent) {
        this.transactionId = transactionId;
        this.policyNumber = policyNumber;
        this.amount = amount;
        this.transactionDate = transactionDate;
        this.fraudulent = fraudulent;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public double getAmount() {
        return amount;
    }

    public boolean getFraudulent() {
        return fraudulent;
    }
}
