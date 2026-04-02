package com.neeltech.account.api.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.neeltech.account.api.entity.Account;

/**
 * Repository class for Account to handle DB transactions
 */
@Repository
public interface AccountRepository extends CrudRepository<Account, Long> {

	/**
	 * In memory account map
	 */
	public Map<Long, Account> _accountMap = new HashMap<Long, Account>();

	/**
	 * Repository method to get Account for given account number from the DB
	 * @param accountNumber
	 * @return Account
	 */
	public Account findByAccountNumber(String accountNumber);
	
	/**
	 * Repository method to get all Accounts from the DB
	 */
	public List<Account> findAll();
}
