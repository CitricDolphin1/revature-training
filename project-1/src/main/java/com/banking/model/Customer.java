package com.banking.model;

import java.io.IOException;
import java.sql.SQLException;

import com.banking.utility.*;

public class Customer {
    
    private static NumberUtility nu = NumberUtility.getInstance();

    private int id;
    public String name;
    public String email;
    public String phone;

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }

    public Customer(int id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public static Customer newCustomer() throws IOException, SQLException {
        String newName;
        String newPhone;

        System.out.println("Enter name: ");
        newName = InputUtility.strInput();
        System.out.println("Enter phone number: ");
        newPhone = InputUtility.getPhone();

        System.out.println("Enter email address: ");
        String newEmail = InputUtility.getEmail();

        return new Customer(nu.getCustomerId(), newName, newEmail, newPhone);
    }
    
    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Email: " + email + " | Phone: " + phone;
    }

}
