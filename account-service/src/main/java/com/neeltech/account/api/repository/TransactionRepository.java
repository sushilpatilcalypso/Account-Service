package com.neeltech.account.api.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.neeltech.account.api.entity.Transaction;

/**
 * Repository class for 'Transaction' to handle DB transactions
 */
@Repository
public interface TransactionRepository extends CrudRepository<Transaction, Long>	 {

	/**
	 * In memory transaction map
	 */
	public Map<Long, Transaction> _transactionMap = new HashMap<Long, Transaction>();
	
	/**
	 * Repository method to get all transactions from the DB
	 */
	public List<Transaction> findAll();
}
