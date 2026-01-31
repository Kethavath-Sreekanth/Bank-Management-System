package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.AccountDao;
import com.qsp.bank_management_system.dto.Account;
import com.qsp.bank_management_system.dto.Card;
import com.qsp.bank_management_system.exception.AccountIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class AccountService {
	
	@Autowired
	AccountDao accountDao;
	@Autowired
	ResponseStructure<Account> responseStructure;
	@Autowired
	ResponseStructureList<Account> responseStructureList;
	
	public ResponseEntity<ResponseStructure<Account>> saveAccount(Account account) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Successfully Account inserted to DB");
		responseStructure.setData(accountDao.saveAccount(account));
    	return new ResponseEntity<ResponseStructure<Account>>(responseStructure,HttpStatus.CREATED);
    }
    public ResponseEntity<ResponseStructure<Account>> fetchAccountById(int accountId) {
    	Account account=accountDao.fetchAccountById(accountId);
    	if(account!=null) {
    	responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Successfully Account fetched from DB");
		responseStructure.setData(accountDao.fetchAccountById(accountId));
    	return new ResponseEntity<ResponseStructure<Account>>(responseStructure,HttpStatus.FOUND);
    }else {
    	throw new AccountIdNotFound();
    }
    }
    public ResponseEntity<ResponseStructure<Account>> deleteAccountById(int accountId) {
    	Account account=accountDao.fetchAccountById(accountId);
    	if(account!=null) {
    	responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Successfully Account deleted from DB");
		responseStructure.setData(accountDao.deleteAccountById(accountId));
    	return new ResponseEntity<ResponseStructure<Account>>(responseStructure,HttpStatus.OK);
    }else {
    	throw new AccountIdNotFound();
    }
    }
    public ResponseEntity<ResponseStructure<Account>> updateAccountById(int oldAccountId,Account newAccount) {
    	Account account=accountDao.fetchAccountById(oldAccountId);
    	if(account!=null) {
    	responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Successfully Account Updated from DB");
		responseStructure.setData(accountDao.updateAccountById(oldAccountId, newAccount));
    	return new ResponseEntity<ResponseStructure<Account>>(responseStructure,HttpStatus.OK);
    }else {
    	throw new AccountIdNotFound();
    }
  }
    public ResponseEntity<ResponseStructureList<Account>> fetchAllAccount(){
    	responseStructureList.setStatusCode(HttpStatus.OK.value());
    	responseStructureList.setMessage("Successfully all Account fetched from DB");
    	responseStructureList.setData(accountDao.fetchAllAccount());;
    	return new ResponseEntity<ResponseStructureList<Account>>(responseStructureList,HttpStatus.OK);
    }
    
    public ResponseEntity<ResponseStructure<Account>> addExistingAccountToExistingCard(int accountId,int cardId) {
    	Account account=accountDao.fetchAccountById(accountId);
    	if(account!=null) {
    	responseStructure.setStatusCode(HttpStatus.OK.value());
    	responseStructure.setMessage("Successfully Add Existing account to Existing Card");
    	responseStructure.setData(accountDao.addExistingAccountToExistingCard(accountId, cardId));
    	return new ResponseEntity<ResponseStructure<Account>>(responseStructure,HttpStatus.OK);
    }else {
    	throw new AccountIdNotFound();
    }
    }
    public ResponseEntity<ResponseStructure<Account>> addNewCardToExistingAccount(int accountId,Card newCard) {
    	responseStructure.setStatusCode(HttpStatus.OK.value());
    	responseStructure.setMessage("Successfully Add Newcard to Existing Account");
    	responseStructure.setData(accountDao.addNewCardToExistingAccount(accountId, newCard));
    	return new ResponseEntity<ResponseStructure<Account>>(responseStructure,HttpStatus.OK);
    }


}
