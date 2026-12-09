package com.banking.utility;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("NumberUtility Tests")
class NumberUtilityTest {

    private NumberUtility util;

    @BeforeEach
    void setUp() {
        util = NumberUtility.getInstance();
    }

    @Test
    @DisplayName("getInstance returns the same instance (singleton pattern)")
    void getInstance_returnsSameInstance() {
        NumberUtility instance1 = NumberUtility.getInstance();
        NumberUtility instance2 = NumberUtility.getInstance();
        assertSame(instance1, instance2, "getInstance should return the same singleton instance");
    }

    @Test
    @DisplayName("getCustomerId returns the current value and increments it")
    void getCustomerId_returnsAndIncrements() {
        int first = util.getCustomerId();
        int second = util.getCustomerId();
        assertEquals(first + 1, second, "getCustomerId should increment after each call");
    }

    @Test
    @DisplayName("getAccountId returns the current value and increments it")
    void getAccountId_returnsAndIncrements() {
        int first = util.getAccountId();
        int second = util.getAccountId();
        assertEquals(first + 1, second, "getAccountId should increment after each call");
    }

    @Test
    @DisplayName("getTransactionId returns the current value and increments it")
    void getTransactionId_returnsAndIncrements() {
        int first = util.getTransactionId();
        int second = util.getTransactionId();
        assertEquals(first + 1, second, "getTransactionId should increment after each call");
    }

    @Test
    @DisplayName("getTransferReference returns a reference in the format R-N")
    void getTransferReference_formatIsR_N() {
        String ref = util.getTransferReference();
        assertTrue(ref.matches("^R-\\d+$"), "Transfer reference should match format R-N where N is a number");
    }

    @Test
    @DisplayName("getTransferReference increments with each call")
    void getTransferReference_increments() {
        String first = util.getTransferReference();
        String second = util.getTransferReference();
        int firstNum = Integer.parseInt(first.substring(2));
        int secondNum = Integer.parseInt(second.substring(2));
        assertEquals(firstNum + 1, secondNum, "Transfer reference number should increment after each call");
    }

    @Test
    @DisplayName("setNextCustomerId updates the next customer ID")
    void setters_updateValues_customerId() {
        util.setnextCustomerId(50000);
        int result = util.getCustomerId();
        assertEquals(50000, result, "getCustomerId should return the value set by setNextCustomerId");
    }

    @Test
    @DisplayName("setNextAccountId updates the next account ID")
    void setters_updateValues_accountId() {
        util.setNextAccountId(60000);
        int result = util.getAccountId();
        assertEquals(60000, result, "getAccountId should return the value set by setNextAccountId");
    }

    @Test
    @DisplayName("setNextTransactionId updates the next transaction ID")
    void setters_updateValues_transactionId() {
        util.setNextTransactionId(70000);
        int result = util.getTransactionId();
        assertEquals(70000, result, "getTransactionId should return the value set by setNextTransactionId");
    }

    @Test
    @DisplayName("setNextTransferReference updates the next transfer reference")
    void setters_updateValues_transferReference() {
        util.setNextTransferReference(800000);
        String result = util.getTransferReference();
        assertEquals("R-800000", result, "getTransferReference should return the value set by setNextTransferReference");
    }

    @Test
    @DisplayName("multiple getCustomerId calls return sequential IDs")
    void multipleCalls_returnSequentialIds_customerId() {
        int[] results = new int[10];
        for (int i = 0; i < 10; i++) {
            results[i] = util.getCustomerId();
        }
        for (int i = 1; i < 10; i++) {
            assertEquals(results[i - 1] + 1, results[i], "Customer IDs should be sequential");
        }
    }

    @Test
    @DisplayName("multiple getAccountId calls return sequential IDs")
    void multipleCalls_returnSequentialIds_accountId() {
        int[] results = new int[10];
        for (int i = 0; i < 10; i++) {
            results[i] = util.getAccountId();
        }
        for (int i = 1; i < 10; i++) {
            assertEquals(results[i - 1] + 1, results[i], "Account IDs should be sequential");
        }
    }
}
