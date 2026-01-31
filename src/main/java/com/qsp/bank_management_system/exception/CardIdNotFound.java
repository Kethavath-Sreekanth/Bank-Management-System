package com.qsp.bank_management_system.exception;

public class CardIdNotFound extends RuntimeException{
	
	String message="Card Id not found in the DB";

	public String getMessage() {
		return message;
	}

}
