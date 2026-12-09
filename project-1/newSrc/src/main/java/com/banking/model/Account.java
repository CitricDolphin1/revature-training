package com.banking.model;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Map;

import com.banking.BankOperations;
import com.banking.exception.InsufficientBalanceException;
import com.banking.utility.*;

public class Account implements BankOperations {
    
    private static NumberUtility nu = NumberUtility.getInstance();
    private int id;
    private int customerId;
    
    protected String type = "generic";
    protected double balance;
    protected LocalDate creationDate;

    public int getId() {
        return id;
    }
    public int getCustomerId() {
        return customerId;
    }
    public String getType() {
        return type;
    }
    public double getBalance() {
        return balance;
    }
    public LocalDate getCreationDate() {
        return creationDate;
    }

    public Account(int id, int customerId, double balance, LocalDate creationDate) {
        this.id = id;
        this.customerId = customerId;
        this.type = "generic";
        this.balance = balance;
        this.creationDate = creationDate;
    }

    public Account(int customerId, String type, double balance, LocalDate creationDate) throws IOException, SQLException {
        this.id = nu.getAccountId();
        this.customerId = customerId;
        this.type = type;
        this.balance = balance;
        this.creationDate = creationDate;
    }

    protected Account(String type, Map<Integer, Customer> customers) throws IOException, SQLException {
        Customer customer = null;
        int incomingCustomerId = 0;

        while (customer == null) {
            System.out.println("Enter customer ID: ");
            incomingCustomerId = InputUtility.getInt();
            customer = customers.get(incomingCustomerId);
            if (customer == null) {
                System.out.println("Invalid customer ID, try again: ");
            }
        }

        this(incomingCustomerId, type, 0, LocalDate.now());

        double startingBalance = 0;
        do {
            System.out.println("Enter initial deposit amount: ");
            startingBalance = InputUtility.getFundAmt();
        } while (!balanceIsValid(startingBalance)); //It gets subtracted in the actual validity check, so it needs to be negative here

        this.balance = startingBalance;
    }

    protected boolean balanceIsValid(double proposedBalance) {
        return true;
    }

    @Override
    public Transaction deposit(double amt) throws IOException, SQLException {
        balance += amt;
        return new Transaction("deposit", this.id, amt);
    }

    @Override
    public Transaction withdraw(double amt) throws InsufficientBalanceException, IOException, SQLException {
        if (balanceIsValid(balance - amt)) {
            balance -= amt;
        } else {
            throw new InsufficientBalanceException("Invalid balance after withdrawal.");
        }

        return new Transaction("withdrawal", this.id, amt);
    }

    @Override
    public String toString() {
        return "Account ID: " + id + " | Customer ID: " + customerId + " | Type: " + type + " | Balance: " + balance + " | Created On: " + creationDate.toString();
    }

}
