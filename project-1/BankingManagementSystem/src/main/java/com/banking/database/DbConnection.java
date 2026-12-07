package com.banking.database;
import java.sql.*;
import java.time.LocalDate;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.banking.model.*;
import com.banking.exception.*;
import java.util.*;

public class DbConnection {
	
	private String getPassword() throws IOException {
		String path = "./rootPassword.txt";
		String data = new String(Files.readAllBytes(Paths.get(path)));
		return data;
	}
	
	private Connection getConnection() throws IOException, SQLException {
		String password = getPassword();
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/", "root", password);
		String makeDb = "CREATE DATABASE IF NOT EXISTS bankingSystem";
		String useDb = "USE bankingSystem";
		
		PreparedStatement makeStmt = conn.prepareStatement(makeDb);
		makeStmt.execute();
		
		PreparedStatement useStmt = conn.prepareStatement(useDb);
		useStmt.execute();
		
		return conn;
	}
	
	public void init() throws IOException, SQLException {
		try {
			Connection conn = getConnection();
			
			String makeCustomerTable = ""
					+ "CREATE TABLE IF NOT EXISTS Customers ( "
					+ "CustomerID INT PRIMARY KEY, "
					+ "Name VARCHAR(100), "
					+ "Email VARCHAR(50), "
					+ "Phone CHAR(10)"
					+ ");";
			
			String makeAccountTable = ""
					+ "CREATE TABLE IF NOT EXISTS Accounts ( "
					+ "AccountID INT PRIMARY KEY, "
					+ "Balance DOUBLE, "
					+ "Type CHAR(7), "
					+ "CreationDate DATE, "
					+ "CustomerID INT, "
					+ "FOREIGN KEY (CustomerID) REFERENCES Customers(CustomerID)"
					+ ");";
			
			String makeTransactionTable = ""
					+ "CREATE TABLE IF NOT EXISTS Transactions ( "
					+ "TransactionID INT PRIMARY KEY, "
					+ "Type VARCHAR(10), "
					+ "Amount DOUBLE, "
					+ "FromAccountID INT, "
					+ "ToAccountID INT, "
					+ "FOREIGN KEY (FromAccountID) REFERENCES Accounts(AccountID), "
					+ "FOREIGN KEY (ToAccountID) REFERENCES Accounts(AccountID)"
					+ ");";
			
			PreparedStatement customers = conn.prepareStatement(makeCustomerTable);
			customers.execute();
			
			PreparedStatement accounts = conn.prepareStatement(makeAccountTable);
			accounts.execute();
			
			PreparedStatement transactions = conn.prepareStatement(makeTransactionTable);
			transactions.execute();
			
			conn.close();
			
			
		} catch (IOException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return;
	}
	
	public void addCustomer(Customer customer) throws IOException, SQLException {
		String sql = "INSERT INTO Customers (CustomerID, Name, Email, Phone) "
				+ "VALUES (?, ?, ?, ?);";
		int id = customer.getId();
		String name = customer.getName();
		String email = customer.getEmail();
		String phone = customer.getPhone();
		
		Connection conn = getConnection();
		
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setInt(1, id);
		stmt.setString(2, name);
		stmt.setString(3,  email);
		stmt.setString(4, phone);
		
		stmt.execute();
		
		conn.close();
		
		return;
		
	}
	
	public Customer getCustomer(int findId) throws IOException, SQLException, InvalidAccountException {
		String sql = "SELECT * FROM Customers WHERE CustomerID = ?";
		Connection conn = getConnection();
		
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setInt(1, findId);
		ResultSet results = stmt.executeQuery();
		
		int id = -1;
		String name = "";
		String email = "";
		String phone = "";
		
		while (results.next()) {
			id = results.getInt("CustomerID");
			name = results.getString("Name");
			email = results.getString("Email");
			phone = results.getString("Phone");
		}
		
		conn.close();
		
		if (id == -1) {
			throw new InvalidAccountException("Customer not found in DB.");
		}
		
		return new Customer(id, name, email, phone);
	}
	
	public void addAccount(Account acct) throws IOException, SQLException {
		String sql = "INSERT INTO Accounts (AccountID, Balance, Type, CreationDate, CustomerID) "
				+ "VALUES (?, ?, ?, ?, ?)";
		int id = acct.getId();
		int customerId = acct.getCustomerId();
		double balance = acct.getBalance();
		String type = acct.getType();
		java.sql.Date date = java.sql.Date.valueOf(acct.getCreationDate());
		
		Connection conn = getConnection();
		
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setInt(1, id);
		stmt.setDouble(2, balance);
		stmt.setString(3, type);
		stmt.setDate(4, date);
		stmt.setInt(5, customerId);
		
		stmt.execute();
		
		conn.close();
	}
	
	public Account getAccount(int findId) throws IOException, SQLException, InvalidAccountException {
		String sql = "SELECT * FROM Accounts WHERE AccountID = ?";
		
		Connection conn = getConnection();
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setInt(1, findId);
		
		ResultSet results = stmt.executeQuery();
		
		int id = -1;
		int customerId = 0;
		String type = "";
		double balance = 0.0;
		LocalDate creationDate = LocalDate.now();
		
		while (results.next()) {
			id = results.getInt("AccountID");
			customerId = results.getInt("CustomerID");
			type = results.getString("Type");
			balance = results.getDouble("Balance");
			creationDate = java.sql.Date.valueOf(results.getString("CreationDate")).toLocalDate();
		}
		
		conn.close();
		
		if (id == -1) {
			throw new InvalidAccountException("Account not found in DB.");
		}
		
		switch (type) {
		case "generic": {
			return new Account(id, customerId, balance, creationDate);
		}
		case "current": {
			return new CurrentAccount(id, customerId, balance, creationDate);
		}
		case "savings": {
			return new SavingsAccount(id, customerId, balance, creationDate);
		}
		}
		
		//should be unreachable, but prevents compiler errors
		return new Account(id, customerId, balance, creationDate);
	}
	
	public List<Account> getCustomerAccounts(int findId) throws IOException, SQLException {
		String sql = "SELECT * FROM Accounts WHERE CustomerID = ?";
		
		Connection conn = getConnection();
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setInt(1, findId);
		
		ResultSet results = stmt.executeQuery();
		
		List<Account> foundAccounts = new ArrayList<Account>();
		
		while (results.next()) {
			int id = results.getInt("AccountID");
			int customerId = results.getInt("CustomerID");
			String type = results.getString("Type");
			double balance = results.getDouble("Balance");
			LocalDate creationDate = java.sql.Date.valueOf(results.getString("CreationDate")).toLocalDate();
			
			switch (type) {
			case "generic": {
				foundAccounts.add(new Account(id, customerId, balance, creationDate));
				break;
			}
			case "current": {
				foundAccounts.add(new CurrentAccount(id, customerId, balance, creationDate));
				break;
			}
			case "savings": {
				foundAccounts.add(new SavingsAccount(id, customerId, balance, creationDate));
				break;
			}
			}
		}
		
		conn.close();
		return foundAccounts;
	}
	
	public void addTransaction(Transaction transaction) throws IOException, SQLException {
		String sqlTransfer = "INSERT INTO Transactions (TransactionID, Type, Amount, ToAccountID, FromAccountID) "
				+ "VALUES (?, ?, ?, ?, ?);";
		String sqlNormal = "INSERT INTO Transactions (TransactionID, Type, Amount, ToAccountID) "
				+ "VALUES (?, ?, ?, ?);";
		
		int id = transaction.getId();
		String type = transaction.getType();
		double amount = transaction.getAmount();
		int fromAcct = transaction.getFromAcct();
		int toAcct = transaction.getToAcct();
		
		String sql = "";
		if (type == "transfer") {
			sql = sqlTransfer;
		} else {
			sql = sqlNormal;
		}
		
		Connection conn = getConnection();
		PreparedStatement stmt = conn.prepareStatement(sql);
		
		stmt.setInt(1, id);
		stmt.setString(2, type);
		stmt.setDouble(3, amount);
		stmt.setInt(4, toAcct);
		if (type == "transfer") {
			stmt.setInt(5, fromAcct);
		}
		
		stmt.execute();
		conn.close();
		return;
		
	}
	
	public List<Transaction> getAllTransactions() throws IOException, SQLException {
		String sql = "SELECT * FROM Transactions";
		
		Connection conn = getConnection();
		PreparedStatement stmt = conn.prepareStatement(sql);
		ResultSet results = stmt.executeQuery();
		
		List<Transaction> history = new ArrayList<Transaction>();
		
		while (results.next()) {
			int id = results.getInt("TransactionID");
			String type = results.getString("Type");
			double amt = results.getDouble("Amount");
			int toAccount = results.getInt("ToAccountID");
			int fromAccount = results.getInt("FromAccountID");
			if (results.wasNull()) {
				fromAccount = -1;
			}
			
			history.add(new Transaction(id, type, toAccount, fromAccount, amt));
		}
		
		conn.close();
		return history;
		
	}
	
	public int getHighestCustomerId() throws IOException, SQLException {
		return getTableMaxId("Customers", "CustomerID");
	}
	
	public int getHighestAccountId() throws IOException, SQLException {
		return getTableMaxId("Accounts", "AccountID");
	}
	
	public int getHighestTransactionId() throws IOException, SQLException {
		return getTableMaxId("Transactions", "TransactionID");
	}
	
	private int getTableMaxId(String tableName, String fieldName) throws IOException, SQLException {
		String sql = "SELECT MAX(" + fieldName + ") AS MaxID FROM " + tableName;
		
		Connection conn = getConnection();
		PreparedStatement stmt = conn.prepareStatement(sql);
		ResultSet results = stmt.executeQuery();
		int maxId = -1;
		
		while (results.next()) {
			maxId = results.getInt("MaxID") - 1;
		}
		
		conn.close();
		return maxId;
	}
	
	
	public Map<Integer, Customer> getAllCustomers() throws IOException, SQLException {
		String sql = "SELECT * from Customers";
		Connection conn = getConnection();
		PreparedStatement stmt = conn.prepareStatement(sql);
		
		ResultSet results = stmt.executeQuery();
		
		Map<Integer, Customer> customers = new HashMap<>();
		
		while (results.next()) {
			int id = results.getInt("CustomerID");
			String name = results.getString("Name");
			String email = results.getString("Email");
			String phone = results.getString("Phone");
			customers.put(id, new Customer(id, name, email, phone));
		}
		
		conn.close();
		return customers;	
	}
	
	public Map<Integer, Account> getAllAccounts() throws IOException, SQLException {
		String sql = "SELECT * from Accounts";
		Connection conn = getConnection();
		PreparedStatement stmt = conn.prepareStatement(sql);
		
		ResultSet results = stmt.executeQuery();
		
		Map<Integer, Account> accounts = new HashMap<>();
		
		while (results.next()) {
			int id = results.getInt("AccountID");
			int customerId = results.getInt("CustomerID");
			String type = results.getString("Type");
			double balance = results.getDouble("Balance");
			LocalDate creationDate = java.sql.Date.valueOf(results.getString("CreationDate")).toLocalDate();
			
			switch (type) {
			case "generic": {
				accounts.put(id, new Account(id, customerId, balance, creationDate));
			}
			case "current": {
				accounts.put(id, new CurrentAccount(id, customerId, balance, creationDate));
			}
			case "savings": {
				accounts.put(id, new SavingsAccount(id, customerId, balance, creationDate));
			}
			}
		}
		
		conn.close();
		return accounts;	
	}
	
	public void updateAccountBalance(int id, double balance) throws IOException, SQLException {
		String sql = ""
				+ "UPDATE Accounts"
				+ "SET Balance = ? "
				+ "WHERE AccountID = ?;";
		
		Connection conn = getConnection();
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setInt(1, id);
		stmt.setDouble(2, balance);
		
		stmt.execute();
		conn.close();
		return;
		
	}
	
}
