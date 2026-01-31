package com.qsp.bank_management_system.exception;

public class AddressIdNotFound extends RuntimeException{
	
	String message="Address Id not found in the DB";

	public String getMessage() {
		return message;
	}

}
