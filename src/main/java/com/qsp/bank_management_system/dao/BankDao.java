package com.qsp.bank_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.bank_management_system.dto.Bank;
import com.qsp.bank_management_system.dto.Branch;
import com.qsp.bank_management_system.repo.BankRepo;

@Repository
public class BankDao {
	    @Autowired
	    BankRepo bankRepo;
	    @Autowired
	    BranchDao branchDao;
	    
	    public Bank saveBank(Bank bank) {
	    	return bankRepo.save(bank);
	    }
	    public Bank fetchBankById(int bankId) {
	    	Optional<Bank> bank=bankRepo.findById(bankId);
	    	if(bank.isPresent()) {
	    		return bank.get();
	    	}else {
	    		return null;
	    	}
	  //  	return bankRepo.findById(bankId).get();
	    }
	    public Bank deleteBankById(int bankId) {
	    	Bank bank =fetchBankById(bankId);
	    	bankRepo.delete(bank);
	    	return bank;
	    }
	    public Bank updateBankById(int oldBankId,Bank newBank) {
	    	newBank.setBankId(oldBankId);
	    	return bankRepo.save(newBank);
	    }
	    public List<Bank> fetchAllBank(){
	    	return bankRepo.findAll();
	    }
	    
	    public Bank addExistingBankToExistingBranch(int bankId,int branchId) {
	    	Bank bank=fetchBankById(bankId);
	    	Branch branch=branchDao.fetchBranchById(branchId);
	    	List<Branch> list=bank.getBranch();
	    	list.add(branch);
	    	bank.setBranch(list);
	    	return saveBank(bank);
	    }
	    public Bank addNewBranchToExstingBank(int bankId,Branch newBranch) {
	    	Bank bank=fetchBankById(bankId);
	    	List<Branch> list=bank.getBranch();
	    	list.add(newBranch);
	    	bank.setBranch(list);
	    	return saveBank(bank);
	    }

}
