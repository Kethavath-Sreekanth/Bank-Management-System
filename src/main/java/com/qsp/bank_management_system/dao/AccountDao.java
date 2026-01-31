package com.qsp.bank_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.bank_management_system.dto.Account;
import com.qsp.bank_management_system.dto.Card;
import com.qsp.bank_management_system.repo.AccountRepo;

@Repository
public class AccountDao {
	
	    @Autowired
	    AccountRepo accountRepo;
	    @Autowired
	    CardDao cardDao;
	    
	    public Account saveAccount(Account account) {
	    	return accountRepo.save(account);
	    }
	    public Account fetchAccountById(int accountId) {
	    	Optional<Account> account=accountRepo.findById(accountId);
	    	if(account.isPresent()) {
	    		return account.get();
	    	}else {
	    		return null;
	    	}
	//    	return accountRepo.findById(accountId).get();
	    }
	    public Account deleteAccountById(int accountId) {
	    	Account account =fetchAccountById(accountId);
	    	accountRepo.delete(account);
	    	return account;
	    }
	    public Account updateAccountById(int oldAccountId,Account newAccount) {
	    	newAccount.setAccountId(oldAccountId);
	    	return accountRepo.save(newAccount);
	    }
	    public List<Account> fetchAllAccount(){
	    	return accountRepo.findAll();
	    }
	    
	    public Account addExistingAccountToExistingCard(int accountId,int cardId) {
	    	Account account=fetchAccountById(accountId);
	    	Card card=cardDao.fetchCardById(cardId);
	    	List<Card> list=account.getCard();
	    	list.add(card);
	    	account.setCard(list);
	    	return saveAccount(account);
	    }
	    public Account addNewCardToExistingAccount(int accountId,Card newCard) {
	    	Account account=fetchAccountById(accountId);
	    	List<Card> list=account.getCard();
	    	list.add(newCard);
	    	account.setCard(list);
	    	return saveAccount(account);	
	    }
	
	     

}
