package com.neeltech.account.api;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.neeltech.account.api.entity.Account;
import com.neeltech.account.api.entity.Transaction;
import com.neeltech.account.api.service.AccountAPIService;

@SpringBootTest
class AccountAPIServiceTests {

	@Autowired
	private AccountAPIService accountService;
	
	Account debitAccount = new Account(0L, "debitNumber", 5000D);
	Account creditAccount = new Account(0L, "creditAccount", 10000D);
	
	@Test
	void testAccountCreation() {	
		accountService.createAccount(debitAccount);
		accountService.createAccount(creditAccount);
		List<Account> accountList = accountService.getAllAccounts();
		assertTrue(accountList!=null && accountList.size()==2);
	}
	
	@Test
	void testMoneyTransfer() {		
		List<Account> accountList = accountService.getAllAccounts();
		assertTrue(accountList!=null && accountList.size()==2);
		
		accountService.transferAmount(debitAccount.getAccountNumber(), creditAccount.getAccountNumber(), 1000D);
		List<Transaction> transactionList = accountService.getAllTransactions();
		assertTrue(transactionList!=null && transactionList.size()==1);
		assertTrue(transactionList.get(0).getTrancsactionAmount()==1000D);
		
		debitAccount = accountService.getAccount(debitAccount.getAccountNumber());
		creditAccount = accountService.getAccount(creditAccount.getAccountNumber());
		assertTrue(debitAccount.getBalance()==4000D);
		assertTrue(creditAccount.getBalance()==11000D);
	}

	@Test
	void testMoneyTransferInsufficientFund() {		
		List<Account> accountList = accountService.getAllAccounts();
		assertTrue(accountList!=null && accountList.size()==2);
		try {
			accountService.transferAmount(debitAccount.getAccountNumber(), creditAccount.getAccountNumber(), 5000D);
		}catch (Exception e) {
			assertTrue(e!=null && e.getMessage().equals("Insufficient balance in the debit account - debitNumber"));
		}
	}

}
