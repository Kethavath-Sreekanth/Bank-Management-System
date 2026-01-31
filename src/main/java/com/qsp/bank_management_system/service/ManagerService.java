package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.ManagerDao;
import com.qsp.bank_management_system.dto.Manager;
import com.qsp.bank_management_system.dto.Owner;
import com.qsp.bank_management_system.exception.ManagerIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class ManagerService {
	      
	
	    @Autowired
	    ManagerDao managerDao;
	    @Autowired
	    ResponseStructure<Manager> responseStructure;
	    @Autowired
	    ResponseStructureList<Manager> responseStructureList;
	    
	    public ResponseEntity<ResponseStructure<Manager>> saveManager(Manager manager) {
	    	responseStructure.setStatusCode(HttpStatus.CREATED.value());
	    	responseStructure.setMessage("Successfully Manager inserted to DB");
	    	responseStructure.setData(managerDao.savemanager(manager));
	    	return new ResponseEntity<ResponseStructure<Manager>>(responseStructure,HttpStatus.CREATED);
	    }
	    public ResponseEntity<ResponseStructure<Manager>> fetchManagerById(int managerId) {
	    	Manager manager=managerDao.fetchManagerById(managerId);
	    	if(manager!=null) {
	    	responseStructure.setStatusCode(HttpStatus.FOUND.value());
	    	responseStructure.setMessage("Successfully Manager fetched from DB");
	    	responseStructure.setData(managerDao.fetchManagerById(managerId));
	    	return new ResponseEntity<ResponseStructure<Manager>>(responseStructure,HttpStatus.FOUND);
	    }else {
	    	throw new ManagerIdNotFound();
	      }
	    }
	    public ResponseEntity<ResponseStructure<Manager>> deleteManagerById(int managerId) {
	    	Manager manager=managerDao.fetchManagerById(managerId);
	    	if(manager!=null) {
	    	responseStructure.setStatusCode(HttpStatus.OK.value());
	    	responseStructure.setMessage("Successfully Manager deleted from DB");
	    	responseStructure.setData(managerDao.deleteManagerById(managerId));
	    	return new ResponseEntity<ResponseStructure<Manager>>(responseStructure,HttpStatus.OK);
	    }else {
	    	throw new ManagerIdNotFound();
	    }
	  }
	    public ResponseEntity<ResponseStructure<Manager>> updateManagerById(int oldManagerId,Manager newManager) {
	    	Manager manager=managerDao.fetchManagerById(oldManagerId);
	    	if(manager!=null) {
	    	responseStructure.setStatusCode(HttpStatus.OK.value());
	    	responseStructure.setMessage("Successfully Manager updated from DB");
	    	responseStructure.setData(managerDao.UpdateManagerById(oldManagerId, newManager));
	    	return new ResponseEntity<ResponseStructure<Manager>>(responseStructure,HttpStatus.OK);
	    }else {
	    	throw new ManagerIdNotFound();
	      }
	    }
	    public ResponseEntity<ResponseStructureList<Manager>> fetchAllManager() {
	    	responseStructureList.setStatusCode(HttpStatus.OK.value());
	    	responseStructureList.setMessage("Successfully all manager fetched from DB");
	    	responseStructureList.setData(managerDao.fetchAllManager());
	    	return new  ResponseEntity<ResponseStructureList<Manager>>(responseStructureList, HttpStatus.OK);
	    }

}
