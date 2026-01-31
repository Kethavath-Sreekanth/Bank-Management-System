package com.qsp.bank_management_system.exception;

public class BankIdNotFound extends RuntimeException{
	
	String message="Bank Id not found in the DB";

	public String getMessage() {
		return message;
	} 

}
