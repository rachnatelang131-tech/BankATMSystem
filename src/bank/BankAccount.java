package bank;

import java.util.ArrayList;

public class BankAccount {

    private String accountHolder;
    private String accountNumber;
    private double balance;

    private ArrayList<Transaction> transactions;

    // Constructor
    public BankAccount(String accountHolder, String accountNumber, double balance) {

        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;

        transactions = new ArrayList<>();

    }

    // Deposit Money
    public void deposit(double amount) {

        if (amount > 0) {

            balance = balance + amount;

            transactions.add(new Transaction("Deposit", amount));

            System.out.println("Money Deposited Successfully!");
            System.out.println("Current Balance: Rs. " + balance);

        } else {

            System.out.println("Invalid Deposit Amount!");

        }
    }

    // Withdraw Money
    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid Withdrawal Amount!");

        } else if (amount > balance) {

            System.out.println("Insufficient Balance!");

        } else {

            balance = balance - amount;

            transactions.add(new Transaction("Withdrawal", amount));

            System.out.println("Withdrawal Successful!");
            System.out.println("Remaining Balance: Rs. " + balance);

        }
    }

    // Check Balance
    public void checkBalance() {

        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Available Balance: Rs. " + balance);

    }

    // Transaction History
    public void showTransactions() {

        if (transactions.isEmpty()) {

            System.out.println("No Transactions Available!");

        } else {

            System.out.println("\n------ TRANSACTION HISTORY ------");

            for (Transaction transaction : transactions) {

                transaction.displayTransaction();

            }
        }
    }
}