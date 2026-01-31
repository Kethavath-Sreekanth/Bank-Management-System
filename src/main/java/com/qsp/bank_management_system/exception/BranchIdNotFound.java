package com.qsp.bank_management_system.exception;

public class BranchIdNotFound extends RuntimeException{
	
	String message="Branch Id not found in the DB";

	public String getMessage() {
		return message;
	}

}
