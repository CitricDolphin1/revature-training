package com.banking.utility;

import java.io.IOException;
import java.security.SecureRandom;
import java.sql.SQLException;

import com.banking.database.DbConnection;

public class NumberUtility {
    
    private SecureRandom random = new SecureRandom();
    private DbConnection db = new DbConnection();

    private int nextCustomerId = 100000;
    private int nextAccountId = 100000;
    private int nextTransactionId = 100000;
    private int nextTransferReference = 1000000;

    private static NumberUtility instance = new NumberUtility();
    private NumberUtility() {};
    public static NumberUtility getInstance() {
        return instance;
    }

    public int getCustomerId() throws IOException, SQLException {
        int id;
        do {
            id = random.nextInt(899999);
            id += 100000;
        } while (db.checkCustomerId(id));

        return id;
    }
    public int getAccountId() throws IOException, SQLException {
        int id;
        do {
            id = random.nextInt(899999);
            id += 100000;
        } while (db.checkAccountId(id));

        return id;
    }
    public int getTransactionId() throws IOException, SQLException {
        int id;
        do {
            id = random.nextInt(899999);
            id += 100000;
        } while (db.checkTransactionId(id));

        return id;
    }
    public String getTransferReference() throws IOException, SQLException {
        int id;
        String idString;
        do {
            id = random.nextInt(8999999);
            id += 1000000;
            idString = "R-" + Integer.toString(id);
        } while (db.checkTransferReference(idString));

        return idString;
    }
}
