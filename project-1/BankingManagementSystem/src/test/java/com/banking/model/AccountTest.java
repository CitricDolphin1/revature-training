package com.banking.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class AccountTest {
	
	@Test
	void test() {
		fail("Not yet implemented");
	}
	
	@Test
	void testNextId() {
		//Default nextId is 0
		assertEquals(Account.nextId, 0);
		//NextID can be set
		Account.setNextId(2);
		assertEquals(Account.nextId, 2);
		//NextID is not changed by manual creation of any type
		Account current = new CurrentAccount(1, 1, 21.0, LocalDate.now());
		Account savings = new SavingsAccount(2, 2, 22.0, LocalDate.now());
		Account base = new Account(3, 3, 23.0, LocalDate.now());
		assertEquals(Account.nextId, 2);
	}


}
