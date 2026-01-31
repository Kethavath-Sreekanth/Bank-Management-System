package com.qsp.bank_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.bank_management_system.dto.Manager;
import com.qsp.bank_management_system.repo.ManagerRepo;

@Repository
public class ManagerDao {
	
	@Autowired
	ManagerRepo managerRepo;
	
	public Manager savemanager(Manager manager) {
		return managerRepo.save(manager);
	}
	public Manager fetchManagerById(int managerId) {
		Optional<Manager> manager=managerRepo.findById(managerId);
		if(manager.isPresent()) {
			return manager.get();
		}else {
			return null;
		}
		// return managerRepo.findById(managerId).get();
	}
	public Manager deleteManagerById(int managerId) {
		Manager manager = fetchManagerById(managerId);
		managerRepo.delete(manager);
		return manager;
	}
	public Manager UpdateManagerById(int oldManagerId,Manager newManager) {
		newManager.setManagerId(oldManagerId);
		return managerRepo.save(newManager);
	}
	
	public List<Manager> fetchAllManager(){
		return managerRepo.findAll();
		
	}

}
