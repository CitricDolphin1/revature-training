package com.banking.utility;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("InputUtility Tests")
class InputUtilityTest {

    @Test
    @DisplayName("isValidEmail with valid email returns true")
    void isValidEmail_validEmail_returnsTrue() {
        assertTrue(InputUtility.isValidEmail("user@example.com"), "Valid email should return true");
    }

    @Test
    @DisplayName("isValidEmail with valid email containing numbers returns true")
    void isValidEmail_validEmailWithNumbers_returnsTrue() {
        assertTrue(InputUtility.isValidEmail("user123@example456.com"), "Valid email with numbers should return true");
    }

    @Test
    @DisplayName("isValidEmail with subdomain returns true")
    void isValidEmail_validWithSubdomain_returnsTrue() {
        assertTrue(InputUtility.isValidEmail("user@mail.example.com"), "Valid email with subdomain should return true");
    }

    @Test
    @DisplayName("isValidEmail with plus sign in local part returns true")
    void isValidEmail_validWithPlusSign_returnsTrue() {
        assertTrue(InputUtility.isValidEmail("user+tag@example.com"), "Valid email with plus sign should return true");
    }

    @Test
    @DisplayName("isValidEmail with too short domain returns false")
    void isValidEmail_tooShort_returnsFalse() {
        assertFalse(InputUtility.isValidEmail("a@b.c"), "Email with 1-char TLD should return false");
    }

    @Test
    @DisplayName("isValidEmail starting with @ returns false")
    void isValidEmail_startsWithAt_returnsFalse() {
        assertFalse(InputUtility.isValidEmail("@example.com"), "Email starting with @ should return false");
    }

    @Test
    @DisplayName("isValidEmail ending with . returns false")
    void isValidEmail_endsWithDot_returnsFalse() {
        assertFalse(InputUtility.isValidEmail("user@example."), "Email ending with . should return false");
    }

    @Test
    @DisplayName("isValidEmail with multiple @ signs returns false")
    void isValidEmail_multipleAtSigns_returnsFalse() {
        assertFalse(InputUtility.isValidEmail("us@@er@example.com"), "Email with multiple @ should return false");
    }

    @Test
    @DisplayName("isValidEmail with null returns false")
    void isValidEmail_null_returnsFalse() {
        assertFalse(InputUtility.isValidEmail(null), "Null email should return false without throwing");
    }

    @Test
    @DisplayName("isValidEmail with empty string returns false")
    void isValidEmail_emptyString_returnsFalse() {
        assertFalse(InputUtility.isValidEmail(""), "Empty string should return false");
    }

    @Test
    @DisplayName("isValidEmail with no dot after @ returns false")
    void isValidEmail_noDotAfterAt_returnsFalse() {
        assertFalse(InputUtility.isValidEmail("userexamplecom"), "Email without @ and . should return false");
    }

    @Test
    @DisplayName("isValidEmail with only @ returns false")
    void isValidEmail_onlyAt_returnsFalse() {
        assertFalse(InputUtility.isValidEmail("@"), "Just @ should return false");
    }

    @Test
    @DisplayName("isValidEmail with single character returns false")
    void isValidEmail_singleChar_returnsFalse() {
        assertFalse(InputUtility.isValidEmail("a"), "Single character should return false");
    }

    @Test
    @DisplayName("isValidEmail with valid long email returns true")
    void isValidEmail_validLongEmail_returnsTrue() {
        assertTrue(InputUtility.isValidEmail("first.last@sub.domain.example.com"), "Long valid email should return true");
    }

    @Test
    @DisplayName("isValidEmail with 6-char minimum valid email returns true")
    void isValidEmail_minimumLengthValid_returnsTrue() {
        assertTrue(InputUtility.isValidEmail("a@b.co"), "Minimum length valid email (a@b.co) should return true");
    }

    @Test
    @DisplayName("isValidEmail with 5-char email returns false")
    void isValidEmail_belowMinimumLength_returnsFalse() {
        assertFalse(InputUtility.isValidEmail("a@b.c"), "Email below minimum length should return false");
    }

    @Test
    @DisplayName("isValidEmail with only whitespace returns false")
    void isValidEmail_whitespace_returnsFalse() {
        assertFalse(InputUtility.isValidEmail("   "), "Whitespace only should return false");
    }

    @Test
    @DisplayName("isValidEmail with special characters in local part returns true")
    void isValidEmail_specialCharsInLocal_returnsTrue() {
        assertTrue(InputUtility.isValidEmail("user.name+tag@domain.com"), "Email with dots and plus in local part should return true");
    }
}
