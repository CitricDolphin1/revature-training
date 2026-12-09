package com.banking.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("InsufficientBalanceException Tests")
class InsufficientBalanceExceptionTest {

    @Test
    @DisplayName("Constructor sets the exception message")
    void constructor_setsMessage() {
        InsufficientBalanceException ex = new InsufficientBalanceException("Insufficient balance.");
        assertEquals("Insufficient balance.", ex.getMessage());
    }

    @Test
    @DisplayName("Exception is an instance of Exception")
    void isInstanceOfException() {
        InsufficientBalanceException ex = new InsufficientBalanceException("Test message");
        assertInstanceOf(Exception.class, ex, "InsufficientBalanceException should be an instance of Exception");
    }

    @Test
    @DisplayName("Exception message is preserved through toString")
    void messagePreservedInToString() {
        InsufficientBalanceException ex = new InsufficientBalanceException("Balance too low.");
        String str = ex.toString();
        assertTrue(str.contains("Balance too low."), "toString should include the exception message");
    }
}
