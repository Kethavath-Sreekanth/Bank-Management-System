package com.qsp.bank_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.bank_management_system.dto.Account;
import com.qsp.bank_management_system.dto.Customer;
import com.qsp.bank_management_system.dto.Loan;
import com.qsp.bank_management_system.exception.CustomerIdNotFound;
import com.qsp.bank_management_system.repo.CustomerRepo;

@Repository
public class CustomerDao {
  @Autowired
   CustomerRepo customerRepo;
  @Autowired
  AccountDao accountDao;
  @Autowired
  LoanDao loanDao;
  
     public Customer saveCustomer(Customer customer) {
    	 return customerRepo.save(customer);
     }
     public Customer fetchCustomerById(int customerId) {
    	 Optional<Customer> customer=customerRepo.findById(customerId);
    	 if(customer!=null) {
    		 return customer.get();
    	 }
    	 else {
    		 throw new CustomerIdNotFound();
    	 }
    //	 return customerRepo.findById(customerId).get();
     }
     public Customer deleteCustomerById(int customerId) {
    	 Customer customer =fetchCustomerById(customerId);
    	 customerRepo.delete(customer);
    	 return customer;
     }
     public Customer updateCustomerById(int oldCustomerId,Customer newCustomer) {
    	 newCustomer.setCustomerId(oldCustomerId);
    	 return customerRepo.save(newCustomer);
     }
     public List<Customer> fetchAllCustomer(){
    	 return customerRepo.findAll();
     }
     
     public Customer addExistingCustomerToExistingAccount(int customerId,int accountId) {
    	 Customer customer =fetchCustomerById(customerId);
    	 Account account=accountDao.fetchAccountById(accountId);
    	 List<Account> list=customer.getAccount();
    	 list.add(account);
    	 customer.setAccount(list);
    	 return saveCustomer(customer);
    			 
     }
     public Customer addNewAccountToExistingCustomer(int customerId,Account newAccount) {
    	 Customer customer=fetchCustomerById(customerId);
    	 List<Account>list=customer.getAccount();
    	 list.add(newAccount);
    	 customer.setAccount(list);
    	 return saveCustomer(customer);
    	 
     }
     
     public Customer addExistingCustomerToExistingLoan(int customerId,int loanId) {
    	 Customer customer=fetchCustomerById(customerId);
    	 Loan loan=loanDao.fetchLoanById(loanId);
    	 List<Loan> list=customer.getLoan();
    	 list.add(loan);
    	 customer.setLoan(list);
    	 return saveCustomer(customer);
     }
   public Customer addNewLoanToExistingCustomer(int customerId,Loan newLoan) {
	   Customer customer=fetchCustomerById(customerId);
	   List<Loan> list=customer.getLoan();
	   list.add(newLoan);
	   customer.setLoan(list);
	   return saveCustomer(customer);
			   
   }
}
