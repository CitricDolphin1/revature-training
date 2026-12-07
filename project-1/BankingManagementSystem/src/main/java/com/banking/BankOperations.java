package com.banking;

import java.io.IOException;
import java.sql.SQLException;
import java.util.*;
import com.banking.model.*;
import com.banking.utility.*;
import com.banking.database.DbConnection;
import com.banking.exception.*;

public class BankOperations {

    DbConnection db = new DbConnection();
    
    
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
		Customer.setNextId(db.getHighestCustomerId() + 1);
		Account.setNextId(db.getHighestAccountId() + 1);
		Transaction.setNextId(db.getHighestTransactionId() + 1);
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
        Customer newCustomer = new Customer();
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
            	try {
            		newAccount = new SavingsAccount(customers);
            	} catch (InsufficientBalanceException e) {
            		System.out.println("Savings account balance must be at least 100. Account creation cancelled.");
            		return;
            	}
                break;
            }
        }

        db.addAccount(newAccount);
        System.out.println(newAccount);
        return;
    }
    
    
    public void viewCustomer() {
    	System.out.println("Enter customer ID:");
    	int id = InputUtility.getInt();
    	Customer customer;
    	
    	try {
    		customer = db.getCustomer(id);
    	} catch (Exception e) {
    		System.out.println("Customer does not exist.");
    		return;
    	}
    	
    	System.out.println(customer.toString());
    	return;
    }
    
    
    public void deposit() throws IOException, SQLException {
    	Map<Integer, Account> accounts = db.getAllAccounts();
    	
    	Transaction transaction;
    	
    	try {
			transaction = Transaction.deposit(accounts);
		} catch (InvalidAccountException e) {
			System.out.println("Invalid account ID, cancelling.");
			return;
		}
    	
    	db.addTransaction(transaction);
    	return;
    }
    
    
    public void withdraw() throws IOException, SQLException {
    	Map<Integer, Account> accounts = db.getAllAccounts();
    	
    	Transaction transaction;
    	
    	try {
			transaction = Transaction.withdraw(accounts);
		} catch (InvalidAccountException e) {
			System.out.println("Invalid account ID, cancelling.");
			return;
		} catch (InsufficientBalanceException e) {
			System.out.println("Insufficient account balance, cancelling.");
			return;
		}
    	
    	db.addTransaction(transaction);
    	return;
    }
    
    
    public void viewBalance() {
    	System.out.println("Enter account ID:");
    	int id = InputUtility.getInt();
    	Account account;
    	
    	try {
    		account = db.getAccount(id);
    	} catch (Exception e) {
    		System.out.println("Account does not exist.");
    		return;
    	}
    	
    	System.out.println("Balance: " + account.getBalance());
    	return;
    }
    
    
    public void transfer() throws IOException, SQLException {
    	Map<Integer, Account> accounts = db.getAllAccounts();
    	
    	Transaction transaction;
    	
    	try {
			transaction = Transaction.transfer(accounts);
		} catch (InvalidAccountException e) {
			System.out.println("Invalid account ID, cancelling.");
			return;
		} catch (InsufficientBalanceException e) {
			System.out.println("Insufficient account balance, cancelling.");
			return;
		}
    	
    	db.addTransaction(transaction);
    	return;
    }
    
    
    public void viewHistory() throws IOException, SQLException {
    	List<Transaction> history = db.getAllTransactions();
    	
    	if (history.isEmpty()) {
    		System.out.println("Transaction history is empty.");
    		return;
    	}
    	
    	System.out.println("ID | Type    | Target Account | Transferring Account | Amount ");
    	System.out.println("--------------------------------------------------------------");
    	
    	for (Transaction entry : history) {
    		String id = Integer.toString(entry.getId());
    		String type = entry.getType();
    		String toAcct = Integer.toString(entry.getToAcct());
    		String fromAcct = entry.getFromAcct() == -1 ? "N/A" : Integer.toString(entry.getFromAcct());
    		String amount = Double.toString(entry.getAmount());
    		System.out.println(id + " | " + type + " | " + toAcct + " | " + fromAcct + " | " + amount);
    	}
    	
    	return;
    }

}
