package com.neeltech.account.api.entity;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Pojo class for Transfer Request
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequest {

	@NotBlank(message = "Debit Account number shouldn't be null or blank.")
	private String debitAccountNumber;
	@NotBlank(message = "Credit Account number shouldn't be null or blank .")
    private String creditAccountNumber;
	@Min(1)
    private double amount;
}
