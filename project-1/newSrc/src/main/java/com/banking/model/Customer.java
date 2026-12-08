package com.banking.model;

import com.banking.utility.InputUtility;

public class Customer {
    private static int nextId = 0;
    
    private int id;
    public String name;
    public String email;
    public String phone;

    public static void setNextId(int newNextId) {
        nextId = newNextId;
    }
    public int getNextId() {
        return nextId;
    }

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

    public static Customer newCustomer() {
        String newName;
        String newPhone;

        System.out.println("Enter name: ");
        newName = InputUtility.strInput();
        System.out.println("Enter phone number: ");
        newPhone = InputUtility.getPhone();

        System.out.println("Enter email address: ");
        String newEmail = InputUtility.getEmail();

        return new Customer(nextId++, newName, newEmail, newPhone);
    }
    
    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Email: " + email + " | Phone: " + phone;
    }

}
