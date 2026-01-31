package com.qsp.bank_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.bank_management_system.dto.Account;
import com.qsp.bank_management_system.dto.Customer;
import com.qsp.bank_management_system.dto.Loan;
import com.qsp.bank_management_system.service.CustomerService;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@RestController
public class CustomerController {
	
	@Autowired
	CustomerService customerService;
	
	@PostMapping("/saveCustomer")
	public ResponseEntity<ResponseStructure<Customer>> saveCustomer(@RequestBody Customer customer) {
   	 return customerService.saveCustomer(customer);
    }
	@GetMapping("/fetchCustomerById")
    public ResponseEntity<ResponseStructure<Customer>> fetchCustomerById(@RequestParam int customerId) {
   	 return customerService.fetchCustomerById(customerId);
    }
	@DeleteMapping("/deleteCustomerById")
    public ResponseEntity<ResponseStructure<Customer>> deleteCustomerById(@RequestParam int customerId) {
   	 return customerService.deleteCustomerById(customerId);
    }
	@PutMapping("/updateCustomerById")
    public ResponseEntity<ResponseStructure<Customer>> updateCustomerById(@RequestParam int oldCustomerId,@RequestBody Customer newCustomer) {
   	 return customerService.updateCustomerById(oldCustomerId, newCustomer);
    }
    @GetMapping("/fetchAllCustomer")
    public ResponseEntity<ResponseStructureList<Customer>> fetchAllCustomer(){
   	 return customerService.fetchAllCustomer();
    }
    @PutMapping("/addExistingCustomerToExistingAccount")
    public ResponseEntity<ResponseStructure<Customer>> addExistingCustomerToExistingAccount(@RequestParam int customerId,@RequestParam int accountId) {
    	return customerService.addExistingCustomerToExistingAccount(customerId, accountId);
    }
    @PutMapping("/addNewAccountToExistingCustomer")
    public ResponseEntity<ResponseStructure<Customer>> addNewAccountToExistingCustomer(@RequestParam int customerId,@RequestBody Account newAccount) {
    	return customerService.addNewAccountToExistingCustomer(customerId, newAccount);
    }
    @PutMapping("/addExistingCustomerToExistingLoan")
    public ResponseEntity<ResponseStructure<Customer>> addExistingCustomerToExistingLoan(@RequestParam int customerId,@RequestParam int loanId) {
    	return customerService.addExistingCustomerToExistingLoan(customerId, loanId);
    }
    @PutMapping("/addNewLoanToExistingCustomer")
    public ResponseEntity<ResponseStructure<Customer>> addNewLoanToExistingCustomer(@RequestParam int customerId,@RequestBody Loan newLoan) {
    	return customerService.addNewLoanToExistingCustomer(customerId, newLoan);
    			
    }

}
