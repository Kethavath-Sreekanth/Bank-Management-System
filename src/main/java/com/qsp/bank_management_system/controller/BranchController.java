package com.qsp.bank_management_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.bank_management_system.dto.Branch;
import com.qsp.bank_management_system.dto.Customer;
import com.qsp.bank_management_system.dto.Employee;
import com.qsp.bank_management_system.service.BranchService;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@RestController
public class BranchController {
	
	@Autowired
	BranchService branchService;
	
	 @PostMapping("/saveBranch")
	 public ResponseEntity<ResponseStructure<Branch>> saveBranch(@RequestBody Branch branch) {
   	  return branchService.saveBranch(branch);
     }
	 @GetMapping("/fetchBranchById")
     public ResponseEntity<ResponseStructure<Branch>> fetchBranchById(@RequestParam  int branchId) {
   	  return branchService.fetchBranchById(branchId);
     }
	 @DeleteMapping("/deleteBranchById")
     public ResponseEntity<ResponseStructure<Branch>> deleteBranchById(@RequestParam int branchId) {
   	  return branchService.deleteBranchById(branchId);
     }
	 @PutMapping("/updateBranchById")
     public ResponseEntity<ResponseStructure<Branch>> updateBranchById(@RequestParam int oldBranchId,@RequestBody Branch newBranch) {
   	  return branchService.updateBranchById(oldBranchId, newBranch);
     }
	 @GetMapping("/fetchAllBranch")
     public ResponseEntity<ResponseStructureList<Branch>> fetchAllBranch(){
   	  return branchService.fetchAllBranch();
     }
	 @PutMapping("/addExistingAddressToExistingBranch")
	 public ResponseEntity<ResponseStructure<Branch>> addExistingAddressToExistingBranch(@RequestParam int addressId,@RequestParam int branchId) {
		 return branchService.addExistingAddressToExistingBranch(addressId, branchId);
				 
	 }
	 @PutMapping("/addExistingManagerToExistingBranch")
	 public ResponseEntity<ResponseStructure<Branch>> addExistingManagerToExistingBranch(@RequestParam int managerId,@RequestParam int branchId) {
		 return branchService.addExistingManagerToExistingBranch(managerId, branchId);
	 }
	 @PutMapping("/addExsitingAtmToExistingBranch")
	 public ResponseEntity<ResponseStructure<Branch>> addExsitingAtmToExistingBranch(@RequestParam int atmId,@RequestParam int branchId) {
		 return branchService.addExsitingAtmToExistingBranch(atmId, branchId);
	 }
	 @PutMapping("/addExistingBranchToExistingCustomer")
	 public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingCustomer(@RequestParam int branchId,@RequestParam int customerId) {
		 return branchService.addExistingBranchToExistingCustomer(branchId, customerId);
	 }
	 @PutMapping("/addNewCustomerToExistingBranch")
	 public ResponseEntity<ResponseStructure<Branch>> addNewCustomerToExistingBranch(@RequestParam int branchId,@RequestBody Customer newCustomer) {
		 return branchService.addNewCustomerToExistingBranch(branchId, newCustomer); 
	 }
	 @PutMapping("/addExistingBranchToExistingEmployee")
	 public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingEmployee(@RequestParam int branchId,@RequestParam int employeeId) {
		 return branchService.addExistingBranchToExistingEmployee(branchId, employeeId);
	 }
	 @PutMapping("/addNewEmployeeToExistingBranch")
	 public ResponseEntity<ResponseStructure<Branch>> addNewEmployeeToExistingBranch(@RequestParam int branchId,@RequestBody Employee newEmployee) {
		return branchService.addNewEmployeeToExistingBranch(branchId, newEmployee); 
	 }

}
