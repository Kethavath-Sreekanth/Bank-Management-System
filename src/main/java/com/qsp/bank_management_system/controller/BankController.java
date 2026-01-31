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

import com.qsp.bank_management_system.dto.Bank;
import com.qsp.bank_management_system.dto.Branch;
import com.qsp.bank_management_system.service.BankService;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@RestController
public class BankController {
	
	@Autowired
	BankService bankService;
	      
	@PostMapping("/saveBank")
	public ResponseEntity<ResponseStructure<Bank>> saveBank(@RequestBody Bank bank) {
    	return bankService.saveBank(bank);
    }
	@GetMapping("/fetchBankById")
    public ResponseEntity<ResponseStructure<Bank>> fetchBankById(@RequestParam  int bankId) {
    	return bankService.fetchBankById(bankId);
    }
	@DeleteMapping("/deleteBankById")
    public ResponseEntity<ResponseStructure<Bank>> deleteBankById(@RequestParam  int bankId) {
    	return bankService.deleteBankById(bankId);
    }
	@PutMapping("/updateBankById")
    public ResponseEntity<ResponseStructure<Bank>> updateBankById(@RequestParam  int oldBankId,@RequestBody Bank newBank) {
    	return bankService.updateBankById(oldBankId, newBank);
    }
	@GetMapping("/fetchAllBank")
    public ResponseEntity<ResponseStructureList<Bank>> fetchAllBank(){
    	return bankService.fetchAllBank();
    }
	@PutMapping("/addExistingBankToExistingBranch")
	public ResponseEntity<ResponseStructure<Bank>> addExistingBankToExistingBranch(@RequestParam int bankId,@RequestParam int branchId) {
		return bankService.addExistingBankToExistingBranch(bankId, branchId);
	}
	@PutMapping("/addNewBranchToExstingBank")
	public ResponseEntity<ResponseStructure<Bank>> addNewBranchToExstingBank(@RequestParam int bankId,@RequestBody Branch newBranch) {
		return bankService.addNewBranchToExstingBank(bankId, newBranch);		
	}

}
