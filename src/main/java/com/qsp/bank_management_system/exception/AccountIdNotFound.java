package com.qsp.bank_management_system.exception;

public class AccountIdNotFound extends RuntimeException{
	
	String message="Account Id not found in the DB";

	public String getMessage() {
		return message;
	}

}
