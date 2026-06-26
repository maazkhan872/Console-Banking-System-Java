package service;

import model.BankAccount;
import model.Transaction;

import java.util.List;

public class BankService {

    private static final double DAILY_WITHDRAW_LIMIT = 25000;

    public boolean authenticate(BankAccount account, int enteredPin) {

        return account.getPin() == enteredPin;
    }

    public boolean deposit(BankAccount account,
                           double amount,
                           String transactionId) {

        if (amount <= 0) {
            return false;
        }

        account.setBalance(
                account.getBalance() + amount
        );

        Transaction transaction =
                new Transaction(
                        transactionId,
                        "DEPOSIT",
                        amount,
                        account.getBalance()
                );

        account.addTransaction(transaction);

        return true;
    }

    public boolean withdraw(BankAccount account,
                            double amount,
                            String transactionId) {

        if (amount <= 0) {
            return false;
        }

        if (amount > account.getBalance()) {
            return false;
        }

        if (account.getWithdrawnToday() + amount >
                DAILY_WITHDRAW_LIMIT) {

            return false;
        }

        account.setBalance(
                account.getBalance() - amount
        );

        account.setWithdrawnToday(
                account.getWithdrawnToday() + amount
        );

        Transaction transaction =
                new Transaction(
                        transactionId,
                        "WITHDRAW",
                        amount,
                        account.getBalance()
                );

        account.addTransaction(transaction);

        return true;
    }

    public boolean transfer(BankAccount sender,
                            BankAccount receiver,
                            double amount,
                            String transactionId) {

        if (amount <= 0) {
            return false;
        }

        if (amount > sender.getBalance()) {
            return false;
        }

        sender.setBalance(
                sender.getBalance() - amount
        );

        receiver.setBalance(
                receiver.getBalance() + amount
        );

        Transaction senderTransaction =
                new Transaction(
                        transactionId,
                        "TRANSFER SENT",
                        amount,
                        sender.getBalance()
                );

        sender.addTransaction(senderTransaction);

        Transaction receiverTransaction =
                new Transaction(
                        transactionId,
                        "TRANSFER RECEIVED",
                        amount,
                        receiver.getBalance()
                );

        receiver.addTransaction(receiverTransaction);

        return true;
    }

    public double checkBalance(BankAccount account) {

        return account.getBalance();
    }

    public boolean changePin(BankAccount account,
                             int oldPin,
                             int newPin) {

        if (account.getPin() != oldPin) {
            return false;
        }

        if (oldPin == newPin) {
            return false;
        }

        account.setPin(newPin);

        return true;
    }

    public void showTransactionHistory(BankAccount account) {

        List<Transaction> transactions =
                account.getTransactionHistory();

        if (transactions.isEmpty()) {

            System.out.println(
                    "\nNo Transactions Found."
            );

            return;
        }

        System.out.println(
                "\n===== TRANSACTION HISTORY ====="
        );

        for (Transaction transaction : transactions) {

            System.out.println(transaction);
        }
    }

    public void showMiniStatement(BankAccount account) {

        List<Transaction> transactions =
                account.getTransactionHistory();

        if (transactions.isEmpty()) {

            System.out.println(
                    "\nNo Transactions Found."
            );

            return;
        }

        System.out.println(
                "\n===== MINI STATEMENT ====="
        );

        int start =
                Math.max(
                        transactions.size() - 5,
                        0
                );

        for (int i = start;
             i < transactions.size();
             i++) {

            System.out.println(
                    transactions.get(i)
            );
        }
    }
}