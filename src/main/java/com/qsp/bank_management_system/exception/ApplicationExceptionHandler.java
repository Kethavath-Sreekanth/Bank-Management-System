package com.qsp.bank_management_system.exception;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.qsp.bank_management_system.util.ResponseStructure;

@RestControllerAdvice
public class ApplicationExceptionHandler {
        @Autowired
        ResponseStructure<String>responseStructure;
        
        @ExceptionHandler(OwnerIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> ownerIdNotFound(OwnerIdNotFound ownerIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(ownerIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(ManagerIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> managerIdNotFound(ManagerIdNotFound managerIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(managerIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(LoanIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> loanIdNotFound(LoanIdNotFound LoanIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(LoanIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(EmployeeIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> employeeIdNotFound(EmployeeIdNotFound employeeIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(employeeIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(CustomerIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> customerIdNotFound(CustomerIdNotFound customerIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(customerIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(CardIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> cardIdNotFound(CardIdNotFound cardIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(cardIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(BranchIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> branchIdNotFound(BranchIdNotFound branchIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(branchIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(BankIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> bankIdNotFound(BankIdNotFound bankIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(bankIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(AtmIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> atmIdNotFound(AtmIdNotFound atmIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(atmIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(AddressIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> addressIdNotFound(AddressIdNotFound addressIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(addressIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(AccountIdNotFound.class)
        public ResponseEntity<ResponseStructure<String>> ownerIdNotFound(AccountIdNotFound accountIdNotFound){
        	responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        	responseStructure.setMessage("Id not present");
        	responseStructure.setData(accountIdNotFound.getMessage());
        	return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
        }
}
