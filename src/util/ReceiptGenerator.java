package util;

import model.BankAccount;
import model.Transaction;

public final class ReceiptGenerator {

    private ReceiptGenerator() {
    }

    public static void printReceipt(
            BankAccount account,
            Transaction transaction) {

        System.out.println();

        System.out.println(
                "======================================"
        );

        System.out.println(
                "           ATM RECEIPT"
        );

        System.out.println(
                "======================================"
        );

        System.out.println(
                "Transaction ID : "
                        + transaction.getTransactionId()
        );

        System.out.println(
                "Account Number : "
                        + account.getAccountNumber()
        );

        System.out.println(
                "Account Holder : "
                        + account.getAccountHolderName()
        );

        System.out.println(
                "Transaction Type : "
                        + transaction.getTransactionType()
        );

        System.out.println(
                "Amount : Rs."
                        + transaction.getAmount()
        );

        System.out.println(
                "Available Balance : Rs."
                        + account.getBalance()
        );

        System.out.println(
                "Date Time : "
                        + transaction.getTransactionDateTime()
        );

        System.out.println(
                "======================================"
        );

        System.out.println();
    }
}