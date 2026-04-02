package com.neeltech.account.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.neeltech.account.api.entity.Account;
import com.neeltech.account.api.entity.Transaction;
import com.neeltech.account.api.entity.TransferRequest;
import com.neeltech.account.api.service.AccountAPIService;

/**
 * Main controller to handle incoming requests
 * 
 */
@RestController
@RequestMapping("/accountAPI")
public class AccountAPIController {

	@Autowired
	private AccountAPIService accountAPIService;

	/**
	 * API to create Account
	 * @param account
	 * @return ResponseEntity<Account>
	 */
	@PostMapping("/createAccount")
	public ResponseEntity<Account> createAccount(@Validated @RequestBody Account account) {
		return new ResponseEntity<Account>(accountAPIService.createAccount(account), HttpStatus.CREATED);
	}

	/**
	 * API to get Account for given account number
	 * @param accountNumber
	 * @return ResponseEntity<Account>
	 */
	@GetMapping("/getAccount/{accountMuber}")
	public ResponseEntity<Account> getAccount(@PathVariable String accountNumber) {
		return new ResponseEntity<Account>(accountAPIService.getAccount(accountNumber), HttpStatus.FOUND);
	}

	/**
	 * API to get all Accounts created in the system
	 * @return ResponseEntity<List<Account>>
	 */
	@GetMapping("/getAllAccounts")
	public ResponseEntity<List<Account>> getAllAccounts() {
		return new ResponseEntity<List<Account>>(accountAPIService.getAllAccounts(), HttpStatus.OK);
	}

	/**
	 * API to transfer money between accounts for given 'TransferRequest'
	 * @param TransferRequest
	 * @return ResponseEntity<String>
	 */
	@PostMapping("/transferAmount")
	public ResponseEntity<String> transferAmount(@Validated @RequestBody TransferRequest request) {
		accountAPIService.transferAmount(request.getDebitAccountNumber(), request.getCreditAccountNumber(), request.getAmount());
		return ResponseEntity.ok("Money transferred successfully");
	}

	/**
	 * API to get all transactions saved in the system
	 * @return ResponseEntity<List<Transaction>>
	 */
	@GetMapping("/getAllTransactions")
	public ResponseEntity<List<Transaction>> getAllTransactions() {
		return new ResponseEntity<List<Transaction>>(accountAPIService.getAllTransactions(), HttpStatus.OK);
	}
	
	/**
	 * API to get all Accounts created in the system
	 * @return ResponseEntity<List<Account>>
	 */
	@GetMapping("/getAllAccountBalance")
	public ResponseEntity<Double> getAllAccountBalance() {
		return new ResponseEntity<Double>(accountAPIService.getAllAccountBalance(), HttpStatus.OK);
	}
}


