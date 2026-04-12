package main_package;
import java.util.*;

// Abstract base class
public abstract class Account {
    protected int accountNumber;
    protected String holderName;
    protected double balance;
    protected List<String> history = new ArrayList<>();

    private static int counter = 1000;

    public Account(String holderName, double balance) {
        this.accountNumber = ++counter;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0)
            throw new InvalidAmountException("Invalid deposit amount!");

        balance += amount;
        history.add("Deposited: " + amount);
    }

    // Abstract withdraw method
    public abstract void withdraw(double amount) throws Exception;

    // Display account details
    public void display() {
        System.out.println("\nAcc No: " + accountNumber +
                "\nName: " + holderName +
                "\nBalance: " + balance);
    }

    // Show transaction history
    public void showTransactions() {
        for (String t : history)
            System.out.println(t);
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}