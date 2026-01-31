package com.qsp.bank_management_system.exception;

public class CustomerIdNotFound extends RuntimeException{
	
	String message="Customer Id not found in the DB";

	public String getMessage() {
		return message;
	}

}
