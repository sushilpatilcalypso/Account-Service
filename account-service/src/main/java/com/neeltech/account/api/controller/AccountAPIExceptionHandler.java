package com.neeltech.account.api.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * ControllerAdvice class to handle exceptions
 */
@RestControllerAdvice
public class AccountAPIExceptionHandler {

	/**
	 * Method to handle MethodArgumentNotValidException
	 * @param excpetion
	 * @return error map - Map<String, String>
	 */
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String, String> handleInvalidArguments(MethodArgumentNotValidException ex){
		Map<String, String> errorMap = new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors().forEach(error -> {
			errorMap.put(error.getField(), error.getDefaultMessage());
		});
		return errorMap;
	}

	/**
	 * Method to handle RuntimeException
	 * @param excpetion
	 * @return error map - Map<String, String>
	 */
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(RuntimeException.class)
	public Map<String, String> handleRuntimeExceptions(RuntimeException ex){
		Map<String, String> errorMap = new HashMap<String, String>();
		errorMap.put("ErrorMessage", ex.getMessage());
		return errorMap;
	}

}
