package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.BankDao;
import com.qsp.bank_management_system.dto.Bank;
import com.qsp.bank_management_system.dto.Branch;
import com.qsp.bank_management_system.exception.BankIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class BankService {
	        
	      @Autowired
	      BankDao bankDao;
	      @Autowired
	      ResponseStructure<Bank> responseStructure;
	      @Autowired
	      ResponseStructureList<Bank> responseStructureList;
	      
	      public ResponseEntity<ResponseStructure<Bank>> saveBank(Bank bank) {
	    	  responseStructure.setStatusCode(HttpStatus.CREATED.value());
	    	  responseStructure.setMessage("Successfully Bank inserted to DB");
	    	  responseStructure.setData(bankDao.saveBank(bank));
	    	  return new ResponseEntity<ResponseStructure<Bank>>(responseStructure,HttpStatus.CREATED);
	      }
	      public ResponseEntity<ResponseStructure<Bank>> fetchBankById(int bankId) {
	    	  Bank bank =bankDao.fetchBankById(bankId);
	    	  if(bank!=null) {
	    	  responseStructure.setStatusCode(HttpStatus.FOUND.value());
	    	  responseStructure.setMessage("Successfully Bank fetched from DB");
	    	  responseStructure.setData(bankDao.fetchBankById(bankId));
	    	  return new ResponseEntity<ResponseStructure<Bank>>(responseStructure,HttpStatus.FOUND);
	      }else {
	    	  throw new BankIdNotFound();
	      }
	     }
	      public ResponseEntity<ResponseStructure<Bank>> deleteBankById(int bankId) {
	    	  Bank bank =bankDao.fetchBankById(bankId);
	    	  if(bank!=null) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully Bank deleted from DB");
	    	  responseStructure.setData(bankDao.deleteBankById(bankId));
	    	  return new ResponseEntity<ResponseStructure<Bank>>(responseStructure,HttpStatus.OK);
	      }else {
	    	  throw new BankIdNotFound();
	      }
	    }
	      public ResponseEntity<ResponseStructure<Bank>> updateBankById(int oldBankId,Bank newBank) {
	    	  Bank bank =bankDao.fetchBankById(oldBankId);
	    	  if(bank!=null) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully Bank updated from DB");
	    	  responseStructure.setData(bankDao.updateBankById(oldBankId, newBank));
	    	  return new ResponseEntity<ResponseStructure<Bank>>(responseStructure,HttpStatus.OK);
	      }else {
	    	  throw new BankIdNotFound();
	      }
	     }
	      public ResponseEntity<ResponseStructureList<Bank>> fetchAllBank(){
	    	  responseStructureList.setStatusCode(HttpStatus.OK.value());
	    	  responseStructureList.setMessage("Successfully all Bank fetched from DB");
	    	  responseStructureList.setData(bankDao.fetchAllBank());
	    	  return new ResponseEntity<ResponseStructureList<Bank>>(responseStructureList,HttpStatus.OK);
	      }
	      public ResponseEntity<ResponseStructure<Bank>> addExistingBankToExistingBranch(int bankId,int branchId) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully Add Existing bank to Existing Branch");
	    	  responseStructure.setData(bankDao.addExistingBankToExistingBranch(bankId, branchId));
	    	  return new ResponseEntity<ResponseStructure<Bank>>(responseStructure,HttpStatus.OK);
	      }
	      public ResponseEntity<ResponseStructure<Bank>> addNewBranchToExstingBank(int bankId,Branch newBranch) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully Add new Branch to Existing bank");
	    	  responseStructure.setData(bankDao.addNewBranchToExstingBank(bankId, newBranch));
	    	  return new ResponseEntity<ResponseStructure<Bank>>(responseStructure,HttpStatus.OK);
	      }

}
