package com.neeltech.account.api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.skyscreamer.jsonassert.JSONAssert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.neeltech.account.api.entity.Account;
import com.neeltech.account.api.repository.AccountRepository;
import com.neeltech.account.api.service.AccountAPIService;

@ExtendWith(SpringExtension.class)
@WebMvcTest(value = AccountAPIController.class)
public class AccountAPIControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private AccountAPIService accountAPIService;

	@MockitoBean
	private AccountRepository accountRepository;

	@Test
	public void TestAccountCreation() throws Exception {
		Account account = new Account(0L, "DEBIT_ACCOUNT_NO", 5000D);
		Mockito.when(accountAPIService.createAccount(Mockito.any(Account.class))).thenReturn(account);

		String accountJSON = "{\"id\":0,\"accountNumber\":\"DEBIT_ACCOUNT_NO\",\"balance\":5000.0}";

		RequestBuilder requestBuilder = MockMvcRequestBuilders
				.post("/accountAPI/createAccount")
				.accept(MediaType.APPLICATION_JSON).content(accountJSON)
				.contentType(MediaType.APPLICATION_JSON);

		MvcResult result = mockMvc.perform(requestBuilder).andReturn();
		MockHttpServletResponse response = result.getResponse();
		assertEquals(HttpStatus.CREATED.value(), response.getStatus());
		JSONAssert.assertEquals(accountJSON, result.getResponse().getContentAsString(), false);		
	}

	@Test
	public void TestMoneyTransfer() throws Exception {
		Account debitAccount = new Account(0L, "DEBIT_ACCOUNT_NO", 5000D);
		Account creditAccount = new Account(0L, "CREDIT_ACCOUNT_NO", 10000D);

		Mockito.when(accountRepository.findByAccountNumber("DEBIT_ACCOUNT_NO")).thenReturn(debitAccount);
		Mockito.when(accountRepository.findByAccountNumber("CREDIT_ACCOUNT_NO")).thenReturn(creditAccount);
		Mockito.when(accountRepository.save(debitAccount)).thenReturn(creditAccount);

		String transferRequestJSON = "{\"debitAccountNumber\":\"DEBIT_ACCOUNT_NO\", \"creditAccountNumber\" : \"CREDIT_ACCOUNT_NO\",	\"amount\" : 2000}";

		RequestBuilder requestBuilder = MockMvcRequestBuilders
				.post("/accountAPI/transferAmount")
				.accept(MediaType.APPLICATION_JSON).content(transferRequestJSON)
				.contentType(MediaType.APPLICATION_JSON);

		MvcResult result = mockMvc.perform(requestBuilder).andReturn();
		MockHttpServletResponse response = result.getResponse();
		assertEquals(HttpStatus.OK.value(), response.getStatus());
		assertEquals("Money transferred successfully", result.getResponse().getContentAsString());		
	}

	@Test
	public void TestValidAPIInput() throws Exception {
		String invalidAccountJSON = "{\"id\":0,\"accountNumber\":\"DEBIT_ACCOUNT_NO\",\"balance\":-2000.0}";
		String errorResult = "{\"balance\":\"must be greater than or equal to 0\"}";

		RequestBuilder requestBuilder = MockMvcRequestBuilders
				.post("/accountAPI/createAccount")
				.accept(MediaType.APPLICATION_JSON).content(invalidAccountJSON)
				.contentType(MediaType.APPLICATION_JSON);

		MvcResult result = mockMvc.perform(requestBuilder).andReturn();
		MockHttpServletResponse response = result.getResponse();
		assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
		assertEquals(errorResult, result.getResponse().getContentAsString());
		
		errorResult = "{\"amount\":\"must be greater than or equal to 1\"}";
		String invalidTransferRequestJSON = "{\"debitAccountNumber\":\"DEBIT_ACCOUNT_NO\", \"creditAccountNumber\" : \"CREDIT_ACCOUNT_NO\",	\"amount\" : -2000}";

		requestBuilder = MockMvcRequestBuilders
				.post("/accountAPI/transferAmount")
				.accept(MediaType.APPLICATION_JSON).content(invalidTransferRequestJSON)
				.contentType(MediaType.APPLICATION_JSON);

		result = mockMvc.perform(requestBuilder).andReturn();
		response = result.getResponse();
		assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
		assertEquals(errorResult, result.getResponse().getContentAsString());
	}

}
