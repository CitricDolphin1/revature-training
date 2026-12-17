package com.banking.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("InvalidAccountException Tests")
class InvalidAccountExceptionTest {

    @Test
    @DisplayName("Constructor sets the exception message")
    void constructor_setsMessage() {
        InvalidAccountException ex = new InvalidAccountException("Account not found.");
        assertEquals("Account not found.", ex.getMessage());
    }

    @Test
    @DisplayName("Exception is an instance of Exception")
    void isInstanceOfException() {
        InvalidAccountException ex = new InvalidAccountException("Test message");
        assertInstanceOf(Exception.class, ex, "InvalidAccountException should be an instance of Exception");
    }

    @Test
    @DisplayName("Exception message is preserved through toString")
    void messagePreservedInToString() {
        InvalidAccountException ex = new InvalidAccountException("Invalid account ID.");
        String str = ex.toString();
        assertTrue(str.contains("Invalid account ID."), "toString should include the exception message");
    }
}
