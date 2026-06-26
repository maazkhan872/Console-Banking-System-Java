package model;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private int pin;

    private double balance;

    private boolean active;

    private double withdrawnToday;

    private List<Transaction> transactionHistory;

    public BankAccount(String accountNumber,
                       String accountHolderName,
                       int pin,
                       double openingBalance) {

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = openingBalance;

        this.active = true;
        this.withdrawnToday = 0.0;

        this.transactionHistory = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public int getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return active;
    }

    public double getWithdrawnToday() {
        return withdrawnToday;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setWithdrawnToday(double withdrawnToday) {
        this.withdrawnToday = withdrawnToday;
    }

    public void addTransaction(Transaction transaction) {
        transactionHistory.add(transaction);
    }

    @Override
    public String toString() {

        return "BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                ", active=" + active +
                '}';
    }
}