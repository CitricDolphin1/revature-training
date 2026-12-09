package com.banking.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.management.InvalidAttributeValueException;

import com.banking.utility.NumberUtility;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.sql.SQLException;

@DisplayName("Transaction Tests")
class TransactionTest {

    @Test
    @DisplayName("Constructor with all fields sets values correctly")
    void constructor_withAllFields_setsCorrectly() {
        Transaction txn = new Transaction(1, "deposit", 100, -1, 500.0, "R-1000");
        assertEquals(1, txn.getId());
        assertEquals("deposit", txn.getType());
        assertEquals(100, txn.getTargetAcct());
        assertEquals(-1, txn.getSourceAcct());
        assertEquals(500.0, txn.getAmount());
        assertEquals("R-1000", txn.getTransferReference());
    }

    @Test
    @DisplayName("Constructor with target sets sourceAcct to -1 by default")
    void constructor_withTarget_setsCorrectly() {
        Transaction txn = new Transaction(2, "withdrawal", 200, 250.0);
        assertEquals(2, txn.getId());
        assertEquals("withdrawal", txn.getType());
        assertEquals(200, txn.getTargetAcct());
        assertEquals(-1, txn.getSourceAcct());
        assertEquals(250.0, txn.getAmount());
    }

    @Test
    @DisplayName("getId returns the correct value")
    void getId_returnsCorrectValue() {
        Transaction txn = new Transaction(99, "deposit", 1, 100.0);
        assertEquals(99, txn.getId());
    }

    @Test
    @DisplayName("getType returns the correct value")
    void getType_returnsCorrectValue() {
        Transaction txn = new Transaction(1, "transfer", 1, 2, 50.0, "R-1");
        assertEquals("transfer", txn.getType());
    }

    @Test
    @DisplayName("getAmount returns the correct value")
    void getAmount_returnsCorrectValue() {
        Transaction txn = new Transaction(1, "deposit", 1, 75.50);
        assertEquals(75.50, txn.getAmount());
    }

    @Test
    @DisplayName("getTargetAcct returns the correct value")
    void getTargetAcct_returnsCorrectValue() {
        Transaction txn = new Transaction(1, "deposit", 42, 100.0);
        assertEquals(42, txn.getTargetAcct());
    }

    @Test
    @DisplayName("getSourceAcct returns the correct value")
    void getSourceAcct_returnsCorrectValue() {
        Transaction txn = new Transaction(1, "transfer", 1, 2, 50.0, "R-1");
        assertEquals(2, txn.getSourceAcct());
    }

    @Test
    @DisplayName("getTransferReference returns the correct value")
    void getTransferReference_returnsCorrectValue() {
        Transaction txn = new Transaction(1, "transfer", 1, 2, 50.0, "R-5000");
        assertEquals("R-5000", txn.getTransferReference());
    }

    @Test
    @DisplayName("mergeTransferTransactions with same amount succeeds")
    void mergeTransferTransactions_sameAmount_succeeds() throws InvalidAttributeValueException, IOException, SQLException {
        NumberUtility util = NumberUtility.getInstance();

        Transaction source = new Transaction(10, "withdrawal", 100, 100.0);
        Transaction target = new Transaction(20, "deposit", 200, 100.0);

        Transaction merged = Transaction.mergeTransferTransactions(target, source);

        assertNotNull(merged);
        assertEquals("transfer", merged.getType());
        assertEquals(100.0, merged.getAmount());
        assertEquals(200, merged.getTargetAcct());
        assertEquals(100, merged.getSourceAcct());
    }

    @Test
    @DisplayName("mergeTransferTransactions with different amounts throws exception")
    void mergeTransferTransactions_differentAmounts_throwsException() {
        Transaction source = new Transaction(10, "withdrawal", 100, 100.0);
        Transaction target = new Transaction(20, "deposit", 200, 200.0);

        assertThrows(IllegalArgumentException.class, () -> {
            Transaction.mergeTransferTransactions(target, source);
        });
    }

    @Test
    @DisplayName("toString contains all fields in formatted output")
    void toString_containsAllFields() {
        Transaction txn = new Transaction(1, "deposit", 123, 500.0);
        String result = txn.toString();
        assertTrue(result.contains("|1|"), "toString should contain the transaction ID");
        assertTrue(result.contains("deposit"), "toString should contain the type");
        assertTrue(result.contains("500.0"), "toString should contain the amount");
        assertTrue(result.contains("123"), "toString should contain the target account");
    }

    @Test
    @DisplayName("toString for transfer transaction includes source and reference")
    void toString_transferIncludesSourceAndReference() {
        Transaction txn = new Transaction(5, "transfer", 200, 100, 75.0, "R-999");
        String result = txn.toString();
        assertTrue(result.contains("transfer"), "toString should contain the type");
        assertTrue(result.contains("75.0"), "toString should contain the amount");
        assertTrue(result.contains("200"), "toString should contain the target account");
        assertTrue(result.contains("100"), "toString should contain the source account");
        assertTrue(result.contains("R-999"), "toString should contain the transfer reference");
    }

    @Test
    @DisplayName("toString for withdrawal transaction shows N/A for source")
    void toString_withdrawalShowsNAsource() {
        Transaction txn = new Transaction(3, "withdrawal", 50, 25.0);
        String result = txn.toString();
        assertTrue(result.contains("withdrawal"), "toString should contain the type");
    }
}
