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

import com.qsp.bank_management_system.dto.Account;
import com.qsp.bank_management_system.dto.Card;
import com.qsp.bank_management_system.service.AccountService;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@RestController
public class AccountController {
	
	  @Autowired
	  AccountService accountService;
	    @PostMapping("/saveAccount")
	    public ResponseEntity<ResponseStructure<Account>> saveAccount(@RequestBody Account account) {
	    	return accountService.saveAccount(account);
	    }
	    @GetMapping("/fetchAccountById")
	    public ResponseEntity<ResponseStructure<Account>> fetchAccountById(@RequestParam int accountId) {
	    	return accountService.fetchAccountById(accountId);
	    }
	    @DeleteMapping("/deleteAccountById")
	    public ResponseEntity<ResponseStructure<Account>> deleteAccountById(@RequestParam int accountId) {
	    	return accountService.deleteAccountById(accountId);
	    }
	    @PutMapping("/updateAccountById")
	    public ResponseEntity<ResponseStructure<Account>> updateAccountById(@RequestParam int oldAccountId,@RequestBody Account newAccount) {
	    	return accountService.updateAccountById(oldAccountId, newAccount);
	    }
	    @GetMapping("/fetchAllAccount")
	    public ResponseEntity<ResponseStructureList<Account>> fetchAllAccount(){
	    	return accountService.fetchAllAccount();
	    }
	    @PutMapping("/addExistingAccountToExistingCard")
	    public ResponseEntity<ResponseStructure<Account>> addExistingAccountToExistingCard(@RequestParam int accountId,@RequestParam int cardId) {
	    	return accountService.addExistingAccountToExistingCard(accountId, cardId);
	    }
	    @PutMapping("/addNewCardToExistingAccount")
	    public ResponseEntity<ResponseStructure<Account>> addNewCardToExistingAccount(@RequestParam int accountId,@RequestBody Card newCard) {
	    	return accountService.addNewCardToExistingAccount(accountId, newCard);
	    }

}
