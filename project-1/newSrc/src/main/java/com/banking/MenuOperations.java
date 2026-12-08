package com.banking;

import java.io.IOException;
import java.sql.SQLException;

import com.banking.model.Account;
import com.banking.model.CurrentAccount;
import com.banking.model.Customer;
import com.banking.model.SavingsAccount;
import com.banking.model.Transaction;
import com.banking.utility.*;
import com.banking.database.DbConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;

import java.util.*;

import javax.management.InvalidAttributeValueException;

public class MenuOperations {

    private static MenuOperations instance = new MenuOperations();
    private MenuOperations() {};
    private DbConnection db = new DbConnection();
    private NumberUtility numUtil = NumberUtility.getInstance();

    public static MenuOperations getInstance() {
        return instance;
    }

    public void init() {
    	try {
			unsafeInit();
		} catch (IOException | SQLException e) {
			System.out.println("DB ERROR, ABORTING!");
			e.printStackTrace();
			System.exit(1);
		}
    }
    
    private void unsafeInit() throws IOException, SQLException {
		db.init();
		numUtil.setNextAccountId(db.getHighestAccountId() + 1);
        numUtil.setnextCustomerId(db.getHighestCustomerId() + 1);
        numUtil.setNextTransactionId(db.getHighestTransactionId() + 1);
        numUtil.setNextTransferReference(db.getHighestTransferReference() + 1);
    }

    public void showMenu() {
        System.out.println("====================================");
        System.out.println("       BANKING MANAGEMENT SYSTEM");
        System.out.println("====================================");
        System.out.println();
        System.out.println("1. Create customer");
        System.out.println("2. Create Bank Account");
        System.out.println("3. View Customer Details");
        System.out.println("4. Deposit Money");
        System.out.println("5. Withdraw Money");
        System.out.println("6. Check Account Balance");
        System.out.println("7. Transfer Money");
        System.out.println("8. View Transaction History");
        System.out.println("9. Exit");
        System.out.println();
    }


    public void createCustomer() throws IOException, SQLException {
        System.out.println();
        Customer newCustomer = Customer.newCustomer();
        db.addCustomer(newCustomer);
        
        System.out.println(newCustomer);
        return;
    }


    public void createAccount() throws IOException, SQLException {
        Map<Integer, Customer> customers = db.getAllCustomers();
    	
    	if (customers.size() == 0) {
            System.out.println();
            System.out.println("Can not create an account without customers.");
            System.out.println();
            return;
        }

        System.out.println();
        System.out.println("Choose account type:");
        System.out.println("1. Current");
        System.out.println("2. Savings");
        int selection = InputUtility.getMenuOption(2);
        Account newAccount = null;

        switch (selection) {
            case 1: {
                newAccount = new CurrentAccount(customers);
                break;
            }
            case 2: {
            	newAccount = new SavingsAccount(customers);
                break;
            }
        }

        db.addAccount(newAccount);
        System.out.println(newAccount);
        return;
    }


    public void viewCustomer() throws IOException, SQLException {
    	System.out.println("Enter customer ID:");
    	int id = InputUtility.getInt();
    	Customer customer;
    	
    	try {
    		customer = db.getCustomer(id);
    	} catch (InvalidAccountException e) {
    		System.out.println("Customer does not exist.");
    		return;
        }
    	
    	System.out.println(customer.toString());

        List<Account> accounts = new ArrayList<>();

        try {
            accounts = db.getCustomerAccounts(id);
        } catch (SQLException e) {
            System.out.println("DATABSE ERROR!");
        } catch (IOException e) {
            System.out.println("DATABASE ERROR!");
            return;
        }

        if (accounts.isEmpty()) {
            return;
        }

        System.out.println("----CUSTOMER ACCOUNTS----");
        for (Account acct : accounts) {
            System.out.println(acct);
        }

    	return;
    }


    public void deposit() throws IOException, SQLException {
    	System.out.println("Enter account ID: ");
        int id = InputUtility.getInt();

        Account acct;
        try {
            acct = db.getAccount(id);
        } catch (InvalidAccountException e) {
            System.out.println("Account ID not found, returning to menu.");
            return;
        }

        System.out.println("Enter amount to deposit: ");
        double amt = InputUtility.getFundAmt();
        Transaction transaction = acct.deposit(amt);

        db.addTransaction(transaction);
        db.updateAccountBalance(id, acct.getBalance());
        return;
    }


    public void withdraw() throws IOException, SQLException {
        System.out.println("Enter account ID: ");
        int id = InputUtility.getInt();

        Account acct;
        try {
            acct = db.getAccount(id);
        } catch (InvalidAccountException e) {
            System.out.println("Account ID not found, returning to menu.");
            return;
        }

        System.out.println("Enter amount to withdraw: ");
        double amt = InputUtility.getFundAmt();

        Transaction transaction;
        try {
            transaction = acct.withdraw(amt);
        } catch (InsufficientBalanceException e) {
            System.out.println("Insufficient balance, returning to menu.");
            return;
        }

        db.addTransaction(transaction);
        db.updateAccountBalance(id, acct.getBalance());
        return;
    }


    public void viewBalance() throws IOException, SQLException {
    	System.out.println("Enter account ID:");
    	int id = InputUtility.getInt();
    	Account account;
    	
    	try {
    		account = db.getAccount(id);
    	} catch (InvalidAccountException e) {
    		System.out.println("Account does not exist.");
    		return;
    	}
    	
    	System.out.println("Balance: " + account.getBalance());
    	return;
    }


    public void transfer() throws IOException, SQLException {
        System.out.println("Enter target account ID: ");
        int targetId = InputUtility.getInt();
        
        Account targetAcct;
        try {
            targetAcct = db.getAccount(targetId);
        } catch (InvalidAccountException e) {
            System.out.println("Account ID not found, returning to menu.");
            return;
        }

        System.out.println("Enter source account ID: ");
        int sourceId = InputUtility.getInt();

        Account sourceAcct;
        try {
            sourceAcct = db.getAccount(sourceId);
        } catch (InvalidAccountException e) {
            System.out.println("Account ID not found, returning to menu.");
            return;
        }

        System.out.println("Enter amount to transfer from " + sourceId + " to " + targetId + ":");
        double amt = InputUtility.getFundAmt();

        Transaction withdrawal;
        try {
            withdrawal = sourceAcct.withdraw(amt);
        } catch (InsufficientBalanceException e) {
            System.out.println("Insufficient balance for transfer, returning to menu.");
            return;
        }

        Transaction deposit = targetAcct.deposit(amt);
        Transaction transfer;
        try {
            transfer = Transaction.mergeTransferTransactions(deposit, withdrawal);
        } catch (InvalidAttributeValueException e) {
            System.out.println("INVALID TRANSFER TRANSACTION! Aborting.");
            System.exit(1);
            return; //unreachable, but the compiler doesn't know this
        }

        db.addTransaction(transfer);
        db.updateAccountBalance(sourceId, sourceAcct.getBalance());
        db.updateAccountBalance(targetId, targetAcct.getBalance());
        return;
    }

    
    public void viewTransactions() throws IOException, SQLException {
        System.out.println("Enter account ID: ");
        int id = InputUtility.getInt();

        try {
            db.getAccount(id);
        } catch (InvalidAccountException e) {
            System.out.println("Account ID not found, returning to menu.");
            return;
        }

        List<Transaction> transactions = db.getAccountTransactions(id);

        System.out.println("|  ID  |   Type   |  Amount  |Target Acct|Source Acct|Reference|");
        System.out.println("--------------------------------------------------------------");
        for (Transaction t : transactions) {
            System.out.println(t);
        }

        return;

    }

    

}
