package com.banking.model;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Map;

public class CurrentAccount extends Account {

    public CurrentAccount(Map<Integer, Customer> customers) throws IOException, SQLException {
        super("current", customers);
    }

    public CurrentAccount(int id, int customerId, double balance, LocalDate creationDate) {
        super(id, customerId, balance, creationDate);
        this.type = "current";
    }

    @Override
    protected boolean balanceIsValid(double amt) {
        if (amt >= 0) {
            return true;
        }
        System.out.println("Balance can not be less than 0.00");
        return false;
    }
    
}
