package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.CustomerDao;
import com.qsp.bank_management_system.dto.Account;
import com.qsp.bank_management_system.dto.Customer;
import com.qsp.bank_management_system.dto.Loan;
import com.qsp.bank_management_system.exception.CustomerIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class CustomerService {
	
	
	      @Autowired
	      CustomerDao customerDao;
	      @Autowired
	      ResponseStructure<Customer> responseStructure;
	      @Autowired
	      ResponseStructureList<Customer> responseStructureList;
	      
	      public ResponseEntity<ResponseStructure<Customer>> saveCustomer(Customer customer) {
	    	  responseStructure.setStatusCode(HttpStatus.CREATED.value());
	    	  responseStructure.setMessage("Successfully Customer inserted to DB");
	    	  responseStructure.setData(customerDao.saveCustomer(customer));
	    	  return new ResponseEntity<ResponseStructure<Customer>>(responseStructure,HttpStatus.CREATED);
	      }
	      public ResponseEntity<ResponseStructure<Customer>> fetchCustomerById(int customerId) {
	    	  Customer customer=customerDao.fetchCustomerById(customerId);
	    	  if(customer!=null) {
	    	  responseStructure.setStatusCode(HttpStatus.FOUND.value());
	    	  responseStructure.setMessage("Successfully Customer fetched from DB");
	    	  responseStructure.setData(customerDao.fetchCustomerById(customerId));
	    	  return new ResponseEntity<ResponseStructure<Customer>>(responseStructure,HttpStatus.FOUND);
	      }else {
	    	  throw new CustomerIdNotFound();
	      }
	      }
	      public ResponseEntity<ResponseStructure<Customer>> deleteCustomerById(int customerId) {
	    	  Customer customer=customerDao.fetchCustomerById(customerId);
	    	  if(customer!=null) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully Customer deleted from DB");
	    	  responseStructure.setData(customerDao.deleteCustomerById(customerId));
	    	  return new ResponseEntity<ResponseStructure<Customer>>(responseStructure,HttpStatus.OK);
	      }else {
	    	  throw new CustomerIdNotFound();
	      }
	      }
	      public ResponseEntity<ResponseStructure<Customer>> updateCustomerById(int oldCustomerId,Customer newCustomer) {
	    	  Customer customer=customerDao.fetchCustomerById(oldCustomerId);
	    	  if(customer!=null) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully Customer Updated from DB");
	    	  responseStructure.setData(customerDao.updateCustomerById(oldCustomerId, newCustomer));
	    	  return new ResponseEntity<ResponseStructure<Customer>>(responseStructure,HttpStatus.OK);
	      }else {
	    	  throw new CustomerIdNotFound();
	      }
	      }
	      public ResponseEntity<ResponseStructureList<Customer>> fetchAllCustomer(){
	    	  responseStructureList.setStatusCode(HttpStatus.OK.value());
	    	  responseStructureList.setMessage("Successfully all Customer fetched from DB");
	    	  responseStructureList.setData(customerDao.fetchAllCustomer());
	    	  return new ResponseEntity<ResponseStructureList<Customer>>(responseStructureList,HttpStatus.OK);
	      }
	      
	      public ResponseEntity<ResponseStructure<Customer>> addExistingCustomerToExistingAccount(int customerId,int accountId) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Succesfully Add Existing Customer to Existing Account");
	    	  responseStructure.setData(customerDao.addExistingCustomerToExistingAccount(customerId, accountId));
	    	  return new ResponseEntity<ResponseStructure<Customer>>(responseStructure,HttpStatus.OK);
	      }
	      public ResponseEntity<ResponseStructure<Customer>> addNewAccountToExistingCustomer(int customerId,Account newAccount) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully add new Account to Existing Customer");
	    	  responseStructure.setData(customerDao.addNewAccountToExistingCustomer(customerId, newAccount));
	    	  return new ResponseEntity<ResponseStructure<Customer>>(responseStructure,HttpStatus.OK);
	      }
	      public ResponseEntity<ResponseStructure<Customer>> addExistingCustomerToExistingLoan(int customerId,int loanId) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully add Existing customer to Existing loan");
	    	  responseStructure.setData(customerDao.addExistingCustomerToExistingLoan(customerId, loanId));
	    	  return new ResponseEntity<ResponseStructure<Customer>>(responseStructure,HttpStatus.OK);
	      }
	      public ResponseEntity<ResponseStructure<Customer>> addNewLoanToExistingCustomer(int customerId,Loan newLoan) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("successfully add new loan to Existing customer");
	    	  responseStructure.setData(customerDao.addNewLoanToExistingCustomer(customerId, newLoan));
	    	 return new ResponseEntity<ResponseStructure<Customer>>(responseStructure,HttpStatus.OK); 
	      }
	      
}
