package com.banking.model;

import javax.management.InvalidAttributeValueException;

public class Transaction {
    private static int nextId = 0;
    private static String nextTransferReference = "";   

    private int id;
    private String type; //Deposit, Withdrawal, Transfer
    private int targetAcct;
    private int sourceAcct = -1;
    private double amt; //Amount
    private String transferReference = "";
    
    public static void setNextId(int newNextId) {
        nextId = newNextId;
    }
    public int getId() {
    	return id;
    }
    public String getType() {
    	return type;
    }
    public int getTargetAcct() {
    	return targetAcct;
    }
    public int getSourceAcct() {
    	return sourceAcct;
    }
    public double getAmount() {
    	return amt;
    }
    public String getTransferReference() {
        return transferReference;
    }

    public static Transaction mergeTransferTransactions(Transaction target, Transaction source) throws InvalidAttributeValueException {
        
        if (target.getAmount() != source.getAmount()) {
            throw new IllegalArgumentException("Transaction amounts must match.");
        }

        return new Transaction("transfer", target.getTargetAcct(), source.getTargetAcct(), target.getAmount());
    }

    public Transaction(int id, String type, int targetAcct, int sourceAcct, double amt, String xRef) {
        this.id = id;
        this.type = type;
        this.targetAcct = targetAcct;
        this.sourceAcct = sourceAcct;
        this.amt = amt;
        this.transferReference = xRef;
    }

    public Transaction(int id, String type, int targetAcct, double amt) {
        this.id = id;
        this.type = type;
        this.targetAcct = targetAcct;
        this.amt = amt;
    }

    public Transaction(String type, int targetAcct, int sourceAcct, double amt) {
        this.id = nextId++;
        this.type = type;
        this.targetAcct = targetAcct;
        this.sourceAcct = sourceAcct;
        this.amt = amt;
    }

    public Transaction(String type, int targetAcct, double amt) {
        this.id = nextId++;
        this.type = type;
        this.targetAcct = targetAcct;
        this.amt = amt;
    }


    // |  ID |   Type   |  Amount |Target Acct|Source Acct|Reference|
    // --------------------------------------------------------------
    @Override
    public String toString() {
        String formattedTargetId = String.format("%1$11s", Integer.toString(targetAcct));
        String formattedSourceId = sourceAcct == -1 ? "    N/A    " : String.format("%1$11s", Integer.toString(targetAcct));
        String formattedAmt = String.format("%1$10s", Double.toString(amt));
        String formattedType = String.format("%1$10s", type);
        String formattedReference = transferReference == ""? "   N/A   ": String.format("%1$9s", transferReference);
        
        return "|" + id + "|" + formattedType + "|" + formattedAmt + "|" + formattedSourceId + "|" + formattedTargetId + "|" + formattedReference;
    }
}
