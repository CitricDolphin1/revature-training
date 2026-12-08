package com.banking.utility;

public class NumberUtility {
    private int nextCustomerId = 100000;
    private int nextAccountId = 100000;
    private int nextTransactionId = 100000;
    private int nextTransferReference = 1000000;

    private static NumberUtility instance = new NumberUtility();
    private NumberUtility() {};
    public static NumberUtility getInstance() {
        return instance;
    }

    public void setnextCustomerId(int newId) {
        nextCustomerId = newId;
    }
    public void setNextAccountId(int newId) {
        nextAccountId = newId;
    }
    public void setNextTransactionId(int newId) {
        nextTransactionId = newId;
    }
    public void setNextTransferReference(int newId) {
        nextTransferReference = newId;
    }

    public int getCustomerId() {
        return nextCustomerId++;
    }
    public int getAccountId() {
        return nextAccountId++;
    }
    public int getTransactionId() {
        return nextTransactionId++;
    }
    public String getTransferReference() {
        return "R-" + Integer.toString(nextTransferReference++);
    }
}
