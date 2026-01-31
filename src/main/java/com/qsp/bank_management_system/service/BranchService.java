package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.BranchDao;
import com.qsp.bank_management_system.dto.Branch;
import com.qsp.bank_management_system.dto.Card;
import com.qsp.bank_management_system.dto.Customer;
import com.qsp.bank_management_system.dto.Employee;
import com.qsp.bank_management_system.exception.BranchIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class BranchService {
	       @Autowired
	       BranchDao branchDao;
	       @Autowired
	       ResponseStructure<Branch> responseStructure;
	       @Autowired
	       ResponseStructureList<Branch> responseStructureList;
	       
	       public ResponseEntity<ResponseStructure<Branch>> saveBranch(Branch branch) {
	    	   responseStructure.setStatusCode(HttpStatus.CREATED.value());
	    	   responseStructure.setMessage("Successfully Branch inserted to DB");
	    	   responseStructure.setData(branchDao.saveBranch(branch));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.CREATED);
	       }
	       public ResponseEntity<ResponseStructure<Branch>> fetchBranchById(int branchId) {
	    	   Branch branch=branchDao.fetchBranchById(branchId);
	    	   if(branch!=null) {
	    	   responseStructure.setStatusCode(HttpStatus.FOUND.value());
	    	   responseStructure.setMessage("Successfully Branch fetched from DB");
	    	   responseStructure.setData(branchDao.fetchBranchById(branchId));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.FOUND);
	       }else {
	    	   throw new BranchIdNotFound();
	       }
	    }
	       public ResponseEntity<ResponseStructure<Branch>> deleteBranchById(int branchId) {
	    	   Branch branch=branchDao.fetchBranchById(branchId);
	    	   if(branch!=null) {
	    	   responseStructure.setStatusCode(HttpStatus.OK.value());
	    	   responseStructure.setMessage("Successfully Branch deleted from DB");
	    	   responseStructure.setData(branchDao.deleteBranchById(branchId));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
	       }else {
	    	   throw new BranchIdNotFound();
	       }
	       }
	       public ResponseEntity<ResponseStructure<Branch>> updateBranchById(int oldBranchId,Branch newBranch) {
	    	   Branch branch=branchDao.fetchBranchById(oldBranchId);
	    	   if(branch!=null) {
	    	   responseStructure.setStatusCode(HttpStatus.OK.value());
	    	   responseStructure.setMessage("Successfully Branch Updated from DB");
	    	   responseStructure.setData(branchDao.updateBranchById(oldBranchId, newBranch));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
	       }else {
	    	   throw new BranchIdNotFound();
	       }
	       }
	       public ResponseEntity<ResponseStructureList<Branch>> fetchAllBranch(){
	    	   responseStructureList.setStatusCode(HttpStatus.OK.value());
	    	   responseStructureList.setMessage("Successfully all Branch fetched from DB");
	    	   responseStructureList.setData(branchDao.fetchAllBranch());
	    	   return new ResponseEntity<ResponseStructureList<Branch>>(responseStructureList,HttpStatus.OK);
	       }
	       public ResponseEntity<ResponseStructure<Branch>> addExistingAddressToExistingBranch(int addressId,int branchId) {
	    	   responseStructure.setStatusCode(HttpStatus.OK.value());
	    	   responseStructure.setMessage("Successfully Add Existing address to existing branch");
	    	   responseStructure.setData(branchDao.addExistingAddressToExistingBranch(addressId, branchId));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
	       }
	       public ResponseEntity<ResponseStructure<Branch>> addExistingManagerToExistingBranch(int managerId,int branchId) {
	    	   responseStructure.setStatusCode(HttpStatus.OK.value());
	    	   responseStructure.setMessage("Successfully Add Existing Manager to Existing Branch");
	    	   responseStructure.setData(branchDao.addExistingManagerToExistingBranch(managerId, branchId));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
	       }
	       public ResponseEntity<ResponseStructure<Branch>> addExsitingAtmToExistingBranch(int atmId,int branchId) {
	    	   responseStructure.setStatusCode(HttpStatus.OK.value());
	    	   responseStructure.setMessage("Successfully Add Exsiting Atm to Existing Branch");
	    	   responseStructure.setData(branchDao.addExsitingAtmToExistingBranch(atmId, branchId));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
	       }
	       public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingCustomer(int branchId,int customerId) {
	    	   responseStructure.setStatusCode(HttpStatus.OK.value());
	    	   responseStructure.setMessage("Successfully Add Existing Branch to Existing Customer");
	    	   responseStructure.setData(branchDao.addExistingBranchToExistingCustomer(branchId, customerId));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
	       }
	       public ResponseEntity<ResponseStructure<Branch>> addNewCustomerToExistingBranch(int branchId,Customer newCustomer) {
	    	   responseStructure.setStatusCode(HttpStatus.OK.value());
	    	   responseStructure.setMessage("Successfully Add new customer to Existing Branch");
	    	   responseStructure.setData(branchDao.addNewCustomerToExistingBranch(branchId, newCustomer));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
	       }
	       public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingEmployee(int branchId,int employeeId) {
	    	   responseStructure.setStatusCode(HttpStatus.OK.value());
	    	   responseStructure.setMessage("Add Existing Branch to Existing Employee");
	    	   responseStructure.setData(branchDao.addExistingBranchToExistingEmployee(branchId, employeeId));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
	       }
	       public ResponseEntity<ResponseStructure<Branch>> addNewEmployeeToExistingBranch(int branchId,Employee newEmployee) {
	    	   responseStructure.setStatusCode(HttpStatus.OK.value());
	    	   responseStructure.setMessage("Successfully Add new Employee to Existing Branch");
	    	   responseStructure.setData(branchDao.addNewEmployeeToExistingBranch(branchId, newEmployee));
	    	   return new ResponseEntity<ResponseStructure<Branch>>(responseStructure,HttpStatus.OK);
	       }

}
