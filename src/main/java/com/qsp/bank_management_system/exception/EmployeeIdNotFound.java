package com.qsp.bank_management_system.exception;

public class EmployeeIdNotFound extends RuntimeException{
	
	String message="Employee Id not found in the DB";

	public String getMessage() {
		return message;
	} 

}
