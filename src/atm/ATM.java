package atm;

import model.BankAccount;
import service.BankService;
import util.AuditLogger;
import util.TransactionIdGenerator;

import java.util.HashMap;
import java.util.Scanner;

public class ATM {

    private final Scanner scanner;
    private final BankService bankService;
    private final HashMap<String, BankAccount> accounts;

    public ATM() {

        scanner = new Scanner(System.in);
        bankService = new BankService();
        accounts = new HashMap<>();

        loadSampleAccounts();
    }

    private void loadSampleAccounts() {

        accounts.put(
                "1001",
                new BankAccount(
                        "1001",
                        "Maaz Khan",
                        1234,
                        50000
                )
        );

        accounts.put(
                "1002",
                new BankAccount(
                        "1002",
                        "Fatima Ahmed",
                        4321,
                        30000
                )
        );

        accounts.put(
                "1003",
                new BankAccount(
                        "1003",
                        "Sara Khan",
                        1111,
                        70000
                )
        );
    }

    public void start() {

        System.out.println("\n====================================");
        System.out.println("      WELCOME TO ATM SYSTEM");
        System.out.println("====================================");

        System.out.print("Enter Account Number : ");
        String accountNumber = scanner.nextLine();

        BankAccount account = accounts.get(accountNumber);

        if (account == null) {

            System.out.println("Account Not Found.");

            AuditLogger.log(
                    "LOGIN FAILED | ACCOUNT NOT FOUND | "
                            + accountNumber
            );

            return;
        }

        int attempts = 3;

        while (attempts > 0) {

            System.out.print("Enter PIN : ");

            int pin = scanner.nextInt();

            if (bankService.authenticate(account, pin)) {

                AuditLogger.log(
                        "LOGIN SUCCESS | "
                                + account.getAccountNumber()
                );

                System.out.println("\nLogin Successful.");

                menu(account);

                return;
            }

            attempts--;

            AuditLogger.log(
                    "LOGIN FAILED | "
                            + account.getAccountNumber()
            );

            System.out.println(
                    "Invalid PIN. Attempts Left : "
                            + attempts
            );
        }

        AuditLogger.log(
                "ACCOUNT LOCKED | "
                        + account.getAccountNumber()
        );

        System.out.println("\nAccount Locked.");
    }

    private void menu(BankAccount account) {

        while (true) {

            System.out.println("\n====================================");
            System.out.println("             ATM MENU");
            System.out.println("====================================");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transfer Money");
            System.out.println("5. Transaction History");
            System.out.println("6. Mini Statement");
            System.out.println("7. Change PIN");
            System.out.println("8. Exit");

            System.out.print("\nEnter Choice : ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    deposit(account);
                    break;

                case 2:
                    withdraw(account);
                    break;

                case 3:
                    checkBalance(account);
                    break;

                case 4:
                    transfer(account);
                    break;

                case 5:
                    bankService.showTransactionHistory(account);
                    break;

                case 6:
                    bankService.showMiniStatement(account);
                    break;

                case 7:
                    changePin(account);
                    break;

                case 8:

                    AuditLogger.log(
                            "LOGOUT | "
                                    + account.getAccountNumber()
                    );

                    System.out.println("\nThank You For Using ATM.");

                    return;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
        private void deposit(BankAccount account) {

            System.out.print("Enter Amount : ");

            double amount = scanner.nextDouble();

            boolean success =
                    bankService.deposit(
                            account,
                            amount,
                            TransactionIdGenerator.generateId()
                    );

            if (success) {

                AuditLogger.log(
                        "DEPOSIT SUCCESS | "
                                + account.getAccountNumber()
                                + " | Amount : " + amount
                );

                System.out.println("\nDeposit Successful.");
                System.out.println("Current Balance : Rs."
                        + bankService.checkBalance(account));

            } else {

                AuditLogger.log(
                        "DEPOSIT FAILED | "
                                + account.getAccountNumber()
                                + " | Amount : " + amount
                );

                System.out.println("\nInvalid Amount.");
            }
        }

        private void withdraw(BankAccount account) {

            System.out.print("Enter Amount : ");

            double amount = scanner.nextDouble();

            boolean success =
                    bankService.withdraw(
                            account,
                            amount,
                            TransactionIdGenerator.generateId()
                    );

            if (success) {

                AuditLogger.log(
                        "WITHDRAW SUCCESS | "
                                + account.getAccountNumber()
                                + " | Amount : " + amount
                );

                System.out.println("\nWithdrawal Successful.");
                System.out.println("Current Balance : Rs."
                        + bankService.checkBalance(account));

            } else {

                AuditLogger.log(
                        "WITHDRAW FAILED | "
                                + account.getAccountNumber()
                                + " | Amount : " + amount
                );

                System.out.println(
                        "\nTransaction Failed.\n" +
                        "Possible Reasons:\n" +
                        "- Invalid Amount\n" +
                        "- Insufficient Balance\n" +
                        "- Daily Withdrawal Limit Exceeded"
                );
            }
        
        
        }
        private void checkBalance(BankAccount account) {

            System.out.println("\n========== ACCOUNT DETAILS ==========");

            System.out.println(
                    "Account Holder : "
                            + account.getAccountHolderName()
            );

            System.out.println(
                    "Account Number : "
                            + account.getAccountNumber()
            );

            System.out.println(
                    "Available Balance : Rs."
                            + bankService.checkBalance(account)
            );

            System.out.println(
                    "Status : "
                            + (account.isActive()
                            ? "ACTIVE"
                            : "BLOCKED")
            );
        }

        private void transfer(BankAccount sender) {

            scanner.nextLine();

            System.out.print("Receiver Account Number : ");

            String receiverAccount =
                    scanner.nextLine();

            BankAccount receiver =
                    accounts.get(receiverAccount);

            if (receiver == null) {

                AuditLogger.log(
                        "TRANSFER FAILED | RECEIVER NOT FOUND | "
                                + receiverAccount
                );

                System.out.println(
                        "\nReceiver Account Not Found."
                );

                return;
            }

            if (sender.getAccountNumber()
                    .equals(receiver.getAccountNumber())) {

                System.out.println(
                        "\nYou Cannot Transfer Money To Your Own Account."
                );

                return;
            }

            System.out.print("Enter Amount : ");

            double amount =
                    scanner.nextDouble();

            boolean success =
                    bankService.transfer(
                            sender,
                            receiver,
                            amount,
                            TransactionIdGenerator.generateId()
                    );

            if (success) {

                AuditLogger.log(
                        "TRANSFER SUCCESS | FROM "
                                + sender.getAccountNumber()
                                + " TO "
                                + receiver.getAccountNumber()
                                + " | Amount : "
                                + amount
                );

                System.out.println(
                        "\nTransfer Successful."
                );

                System.out.println(
                        "Current Balance : Rs."
                                + bankService.checkBalance(sender)
                );

            } else {

                AuditLogger.log(
                        "TRANSFER FAILED | FROM "
                                + sender.getAccountNumber()
                                + " TO "
                                + receiver.getAccountNumber()
                                + " | Amount : "
                                + amount
                );

                System.out.println(
                        "\nTransfer Failed."
                );
            }
        }

        private void changePin(BankAccount account) {

            System.out.print("Enter Old PIN : ");

            int oldPin =
                    scanner.nextInt();

            System.out.print("Enter New PIN : ");

            int newPin =
                    scanner.nextInt();

            boolean success =
                    bankService.changePin(
                            account,
                            oldPin,
                            newPin
                    );

            if (success) {

                AuditLogger.log(
                        "PIN CHANGED | "
                                + account.getAccountNumber()
                );

                System.out.println(
                        "\nPIN Changed Successfully."
                );

            } else {

                AuditLogger.log(
                        "PIN CHANGE FAILED | "
                                + account.getAccountNumber()
                );

                System.out.println(
                        "\nPIN Change Failed."
                );
            }
        }

}