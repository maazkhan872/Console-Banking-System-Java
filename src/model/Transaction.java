package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String transactionId;
    private String transactionType;
    private double amount;
    private double balanceAfterTransaction;
    private LocalDateTime transactionDateTime;

    public Transaction(String transactionId,
                       String transactionType,
                       double amount,
                       double balanceAfterTransaction) {

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.transactionDateTime = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfterTransaction() {
        return balanceAfterTransaction;
    }

    public LocalDateTime getTransactionDateTime() {
        return transactionDateTime;
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return String.format(
                "ID: %s | Type: %s | Amount: %.2f | Balance: %.2f | Date: %s",
                transactionId,
                transactionType,
                amount,
                balanceAfterTransaction,
                transactionDateTime.format(formatter)
        );
    }
}