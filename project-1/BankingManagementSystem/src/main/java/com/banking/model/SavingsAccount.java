package com.banking.model;
import com.banking.exception.*;

import java.time.LocalDate;
import java.util.Dictionary;
import java.util.Map;

public class SavingsAccount extends Account {
    public SavingsAccount(int id, int customerId, double balance, LocalDate creationDate) {
        super(id, customerId, balance, creationDate);
        super.type = "savings";
    }

    public SavingsAccount(Map<Integer, Customer> customers) throws InsufficientBalanceException {
        super("savings", customers);
        if (this.balance < 100) {
        	throw new InsufficientBalanceException("Initial savings balance must be at least 100.");
        }
    }
}