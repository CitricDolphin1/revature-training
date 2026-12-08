package com.banking;

import com.banking.exception.InsufficientBalanceException;
import com.banking.model.Transaction;

public interface BankOperations {
    public Transaction deposit(double amt);
    public Transaction withdraw(double amt) throws InsufficientBalanceException;
}