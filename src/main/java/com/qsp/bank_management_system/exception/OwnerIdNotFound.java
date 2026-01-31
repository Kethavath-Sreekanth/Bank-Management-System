package com.qsp.bank_management_system.exception;

public class OwnerIdNotFound extends RuntimeException{
	
	String message="Owner Id not found in the DB";

	public String getMessage() {
		return message;
	}
			

}
