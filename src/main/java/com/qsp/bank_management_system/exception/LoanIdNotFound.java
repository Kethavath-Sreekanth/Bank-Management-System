package com.qsp.bank_management_system.exception;

public class LoanIdNotFound extends RuntimeException{
	
	String message="Loan Id not found in the DB";

	public String getMessage() {
		return message;
	}

}
