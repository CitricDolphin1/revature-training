package com.banking.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Customer Tests")
class CustomerTest {

    @Test
    @DisplayName("Constructor sets all fields correctly")
    void constructor_setsAllFields() {
        Customer customer = new Customer(1, "John Doe", "john@example.com", "1234567890");
        assertEquals(1, customer.getId());
        assertEquals("John Doe", customer.getName());
        assertEquals("john@example.com", customer.getEmail());
        assertEquals("1234567890", customer.getPhone());
    }

    @Test
    @DisplayName("getId returns the correct value")
    void getId_returnsCorrectValue() {
        Customer customer = new Customer(42, "Test User", "test@test.com", "0000000000");
        assertEquals(42, customer.getId());
    }

    @Test
    @DisplayName("getName returns the correct value")
    void getName_returnsCorrectValue() {
        Customer customer = new Customer(1, "Alice Smith", "alice@example.com", "1111111111");
        assertEquals("Alice Smith", customer.getName());
    }

    @Test
    @DisplayName("toString contains all fields")
    void toString_containsAllFields() {
        Customer customer = new Customer(5, "Bob Jones", "bob@example.com", "5555555555");
        String result = customer.toString();
        assertTrue(result.contains("ID: 5"), "toString should contain the ID");
        assertTrue(result.contains("Name: Bob Jones"), "toString should contain the name");
        assertTrue(result.contains("Email: bob@example.com"), "toString should contain the email");
        assertTrue(result.contains("Phone: 5555555555"), "toString should contain the phone");
    }
}
