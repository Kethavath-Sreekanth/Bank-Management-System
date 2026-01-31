package com.qsp.bank_management_system.exception;

public class ManagerIdNotFound extends RuntimeException{
	
	String message="Manager Id not found in the DB";

	public String getMessage() {
		return message;
	}

}
