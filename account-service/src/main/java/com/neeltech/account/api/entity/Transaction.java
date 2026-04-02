package com.neeltech.account.api.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Model class for Transaction
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
	
	@Id
	@GeneratedValue
	private Long id;
    private String transactionId;    
    private double trancsactionAmount;
    private Date transactionDate;
    private String debitAccountNumber;
    private String creditAccountNumber;

}
