package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.LoanDao;
import com.qsp.bank_management_system.dto.Loan;
import com.qsp.bank_management_system.dto.Manager;
import com.qsp.bank_management_system.exception.LoanIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class LoanService {
	
	   @Autowired
	   LoanDao loanDao;
	   @Autowired
	   ResponseStructure<Loan> responseStructure;
	   @Autowired
	   ResponseStructureList<Loan> responseStructureList;
	   
	   public ResponseEntity<ResponseStructure<Loan>> saveLoan(Loan loan) {
		  responseStructure.setStatusCode(HttpStatus.CREATED.value());
	      responseStructure.setMessage("Successfully Loan inserted to DB");
	     responseStructure.setData(loanDao.saveLoan(loan));
		   return new ResponseEntity<ResponseStructure<Loan>>(responseStructure,HttpStatus.CREATED);
	   }
	   public ResponseEntity<ResponseStructure<Loan>> fetchLoanById(int loanId) {
		   Loan loan=loanDao.fetchLoanById(loanId);
		   if(loan!=null) {
		   responseStructure.setStatusCode(HttpStatus.FOUND.value());
		   responseStructure.setMessage("Successfully Loan fetched from DB");
		   responseStructure.setData(loanDao.fetchLoanById(loanId));
		   return new ResponseEntity<ResponseStructure<Loan>>(responseStructure,HttpStatus.FOUND);
	   }else {
		   throw new LoanIdNotFound();
	   }
	   }
	   public ResponseEntity<ResponseStructure<Loan>> deleteLoanById(int loanId) {
		   Loan loan=loanDao.fetchLoanById(loanId);
		   if(loan!=null) {
		  responseStructure.setStatusCode(HttpStatus.OK.value());
		  responseStructure.setMessage("Successfully Loan deleted from DB");
		  responseStructure.setData(loanDao.deleteLoanById(loanId));
		   return new ResponseEntity<ResponseStructure<Loan>>(responseStructure,HttpStatus.OK);
	   }else {
		   throw new LoanIdNotFound();
	   }
	   }
	   public ResponseEntity<ResponseStructure<Loan>> updateLoanById(int oldLoanId,Loan newLoan) {
		   Loan loan=loanDao.fetchLoanById(oldLoanId);
		   if(loan!=null) {
		   responseStructure.setStatusCode(HttpStatus.OK.value());
		   responseStructure.setMessage("Succesfully Loan Updated from DB");
		   responseStructure.setData(loanDao.updateLoanById(oldLoanId, newLoan));
		   return new ResponseEntity<ResponseStructure<Loan>>(responseStructure,HttpStatus.OK);
	   }else {
		   throw new LoanIdNotFound();
	   }
	   }
	   public ResponseEntity<ResponseStructureList<Loan>> fetchAllLoan(){
		   responseStructureList.setStatusCode(HttpStatus.OK.value());
		   responseStructureList.setMessage("Successfully all Loan fetched from DB");
		   responseStructureList.setData(loanDao.fetchAllLoan());
		   return new ResponseEntity<ResponseStructureList<Loan>>(responseStructureList,HttpStatus.OK);
	   }

}
