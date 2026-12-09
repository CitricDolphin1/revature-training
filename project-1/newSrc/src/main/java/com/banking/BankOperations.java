package com.banking;

import java.io.IOException;
import java.sql.SQLException;

import com.banking.exception.InsufficientBalanceException;
import com.banking.model.Transaction;

public interface BankOperations {
    public Transaction deposit(double amt) throws IOException, SQLException;
    public Transaction withdraw(double amt) throws IOException, SQLException, InsufficientBalanceException;
}