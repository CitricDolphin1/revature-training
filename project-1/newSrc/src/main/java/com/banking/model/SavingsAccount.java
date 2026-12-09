package com.banking.model;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Map;

public class SavingsAccount extends Account {

    public SavingsAccount(Map<Integer, Customer> customers) throws IOException, SQLException {
        super("savings", customers);
    }

    public SavingsAccount(int id, int customerId, double balance, LocalDate creationDate) {
        super(id, customerId, balance, creationDate);
        this.type = "savings";
    }

    @Override
    protected boolean balanceIsValid(double amt) {
        if (amt >= 100) {
            return true;
        }
        System.out.println("Savings account balance can not be less than 100.00");
        return false;
    }
    
}
