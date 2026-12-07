package com.banking.model;
import java.util.*;

import com.banking.exception.*;
import com.banking.utility.InputUtility;

public class Transaction {
    private static int nextId = 0;

    private int id;
    private String type; //Deposit, Withdrawal, Transfer
    private int toAcct;
    private int fromAcct = -1;
    private double amt; //Amount
    
    public static void setNextId(int newNextId) {
        nextId = newNextId;
    }
    
    public int getId() {
    	return id;
    }
    
    public String getType() {
    	return type;
    }
    
    public int getToAcct() {
    	return toAcct;
    }
    
    public int getFromAcct() {
    	return fromAcct;
    }
    
    public double getAmount() {
    	return amt;
    }

    public Transaction(int id, String type, int toAcct, int fromAcct, double amt) {
        this.id = id;
        this.type = type;
        this.toAcct = toAcct;
        this.fromAcct = fromAcct;
        this.amt = amt;
    }

    public Transaction(int id, String type, int toAcct, double amt) {
        this.id = id;
        this.type = type;
        this.toAcct = toAcct;
        this.amt = amt;
    }

    public static Transaction deposit(Map<Integer, Account> accounts) throws InvalidAccountException {
        System.out.println("Enter account number: ");
        int acctNumber = InputUtility.getInt();
        Account acct = getAccount(accounts, acctNumber);
        if (acct == null) {
            throw new InvalidAccountException("Invalid account number.");
        }

        System.out.println("Enter deposit amount: ");
        double depositAmt = InputUtility.getFundAmt();

        acct.deposit(depositAmt);
        return new Transaction(nextId++, "deposit", acctNumber, depositAmt);
    }

    public static Transaction withdraw(Map<Integer, Account> accounts) throws InvalidAccountException, InsufficientBalanceException {
        System.out.println("Enter account number :");
        int acctNumber = InputUtility.getInt();
        Account acct = getAccount(accounts, acctNumber);
        if (acct == null) {
            throw new InvalidAccountException("Invalid account number.");
        }

        System.out.println("Enter withdrawal amount: ");
        double withdrawAmt = InputUtility.getFundAmt();

        acct.withdraw(withdrawAmt);

        return new Transaction(nextId++, "withdrawal", acctNumber, withdrawAmt);
    }

    public static Transaction transfer(Map<Integer, Account> accounts) throws InvalidAccountException, InsufficientBalanceException {
        System.out.println("Enter source account number: ");
        int srcAcctNumber = InputUtility.getInt();
        Account srcAcct = getAccount(accounts, srcAcctNumber);
        if (srcAcct == null) {
            throw new InvalidAccountException("Invalid account number.");
        }

        System.out.println("Enter destination account number: ");
        int destAcctNumber = InputUtility.getInt();
        Account destAcct = getAccount(accounts, destAcctNumber);
        if (destAcct == null) {
            System.out.println("invalid account number, returning to menu.");
            return null;
        }

        System.out.println("Enter amount to transfer from " + srcAcctNumber + " to " + destAcctNumber + ": ");
        double amt = InputUtility.getFundAmt();

        int withdrawStatus = srcAcct.withdraw(amt);
        if (withdrawStatus == 1) {
            System.out.println("Insufficient funds, returning to menu.");
            return null;
        }
        destAcct.deposit(amt);

        return new Transaction(nextId++, "transfer", srcAcctNumber, destAcctNumber, amt);
    }

    private static Account getAccount(Map<Integer, Account> accounts, int id) {
        try {
            return accounts.get(id);
        } catch (Exception e) {
            return null;
        }
    }
}
