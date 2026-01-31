package com.qsp.bank_management_system.exception;

public class AtmIdNotFound extends RuntimeException{
	
	String message="Atm Id not found in the DB";

	public String getMessage() {
		return message;
	}

}
