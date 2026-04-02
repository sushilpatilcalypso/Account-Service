package com.neeltech.account.api.service;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.neeltech.account.api.entity.Account;
import com.neeltech.account.api.entity.Transaction;
import com.neeltech.account.api.repository.AccountRepository;
import com.neeltech.account.api.repository.TransactionRepository;

/**
 * Main service class to handle Account API 
 */
@Service
public class AccountAPIService {

	private Long _accountIDCounter = 1000L;
	private Long _transactionIDCounter = 5000L;
	
	@Autowired
	private AccountRepository _accountRepository;
	
	@Autowired
	private TransactionRepository _transactionRepository;
	
	/**
	 * service method to create Account
	 * @param Account
	 * @return Account
	 */
	public Account createAccount(Account account) {
		account.setId(_accountIDCounter++);
		return _accountRepository.save(account);
	}
	
	/**
	 * service method to get Account for given account number
	 * @param accountNumber
	 * @return
	 */
	public Account getAccount(String accountNumber) {
		Account account = _accountRepository.findByAccountNumber(accountNumber);
		if(account==null)
			throw new RuntimeException("Account not found for account numner - "+accountNumber);
		return account;
	}
	
	/**
	 * service method to get all Accounts created in the system
	 * @return List<Account>
	 */
	public List<Account> getAllAccounts() {		
		List<Account> accountList = _accountRepository.findAll();
		if(accountList==null || accountList.size()<1)
			throw new RuntimeException("No account is created yet.");
		return accountList;
	}
	
	public Double getAllAccountBalance() {		
		List<Account> accountList = _accountRepository.findAll();
		if(accountList==null || accountList.size()<1)
			throw new RuntimeException("No account is created yet.");
		Double  balance = 0.0D;
		for (Account account : accountList) {
			balance+= account.getBalance();
		}			
		return balance;
	}
	
	/**
	 * service method to transfer money between accounts for given 'debitAccountNumber', 'creditAccountNumber' and 'amount'
	 * @param debitAccountNumber
	 * @param creditAccountNumber
	 * @param amount
	 * @return boolean
	 */
	@Transactional
	public boolean transferAmount(String debitAccountNumber, String creditAccountNumber, double amount) {
		 Account debitAccount = _accountRepository.findByAccountNumber(debitAccountNumber);
		 Account creditAccount = _accountRepository.findByAccountNumber(creditAccountNumber);
 
		 if(debitAccount==null )
				throw new RuntimeException("Invalid debit account number - "+debitAccountNumber);
		 if(creditAccount==null )
				throw new RuntimeException("Invalid credit account number - "+creditAccountNumber);
         if (debitAccount.getBalance() < amount) {
             throw new RuntimeException("Insufficient balance in the debit account - "+debitAccountNumber);
         }
 
         debitAccount.setBalance(debitAccount.getBalance() - amount);
         creditAccount.setBalance(creditAccount.getBalance() + amount);
 
         _accountRepository.save(debitAccount);
         _accountRepository.save(creditAccount);
 
         Transaction transaction = new Transaction();
         transaction.setId(_transactionIDCounter++);
         transaction.setTransactionId(UUID.randomUUID().toString());
         transaction.setDebitAccountNumber(debitAccountNumber);
         transaction.setCreditAccountNumber(creditAccountNumber);
         transaction.setTrancsactionAmount(amount);
         transaction.setTransactionDate(new Date());
         _transactionRepository.save(transaction);
		
		return true;
	}
	
	/**
	 * service method to get all transactions saved in the system
	 * @return List<Transaction>
	 */
	public List<Transaction> getAllTransactions() {	
		List<Transaction> transactionList = _transactionRepository.findAll();
		if(transactionList==null || transactionList.size()<1)
			throw new RuntimeException("No money transfer is done yet.");
		return transactionList;
	}
}
