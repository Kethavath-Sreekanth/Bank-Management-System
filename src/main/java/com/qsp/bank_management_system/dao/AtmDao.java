package com.qsp.bank_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.bank_management_system.dto.Atm;
import com.qsp.bank_management_system.repo.AtmRepo;

@Repository
public class AtmDao {
	    @Autowired
	    AtmRepo atmRepo;
	    public Atm saveAtm(Atm atm) {
	    	return atmRepo.save(atm);
	    }
	    public Atm fetchAtmById(int atmId) {
	    	Optional<Atm> atm=atmRepo.findById(atmId);
	    	if(atm.isPresent()) {
	    		return atm.get();
	    	}else {
	    		return null;
	    	}
	   // 	return atmRepo.findById(atmId).get();
	    }
	    public Atm deleteAtmById(int atmId) {
	    	Atm atm=fetchAtmById(atmId);
	    	atmRepo.delete(atm);
	    	return atm;
	    }
	    public Atm updateAtmById(int oldAtmId,Atm newAtm) {
	    	newAtm.setAtmId(oldAtmId);
	    	return atmRepo.save(newAtm);
	    }
	    public List<Atm> fetchAllAtm() {
	    	return atmRepo.findAll();
	    }

}
