package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.AtmDao;
import com.qsp.bank_management_system.dto.Atm;
import com.qsp.bank_management_system.dto.Bank;
import com.qsp.bank_management_system.exception.AtmIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class AtmService {
	
	
	        @Autowired
	        AtmDao atmDao;
	        @Autowired
	        ResponseStructure<Atm> responseStructure;
	        @Autowired
	        ResponseStructureList<Atm> responseStructureList;
	        
	        public ResponseEntity<ResponseStructure<Atm>> saveAtm(Atm atm) {
	        	responseStructure.setStatusCode(HttpStatus.CREATED.value());
	        	responseStructure.setMessage("Successfully Atm inserted to DB");
	        	responseStructure.setData(atmDao.saveAtm(atm));
	        	return new ResponseEntity<ResponseStructure<Atm>>(responseStructure,HttpStatus.CREATED);
	        }
	        public ResponseEntity<ResponseStructure<Atm>> fetchAtmById(int atmId) {
	        	Atm atm=atmDao.fetchAtmById(atmId);
	        	if(atm!=null) {
	        	responseStructure.setStatusCode(HttpStatus.FOUND.value());
	        	responseStructure.setMessage("Successfully Atm fetched from DB");
	        	responseStructure.setData(atmDao.fetchAtmById(atmId));
	        	return new ResponseEntity<ResponseStructure<Atm>>(responseStructure,HttpStatus.FOUND);
	        }else {
	        	throw new AtmIdNotFound();
	        }
	      }
	        public ResponseEntity<ResponseStructure<Atm>> deleteAtmById(int atmId) {
	        	Atm atm=atmDao.fetchAtmById(atmId);
	        	if(atm!=null) {
	        	responseStructure.setStatusCode(HttpStatus.OK.value());
	        	responseStructure.setMessage("Successfully Atm deleted from DB");
	        	responseStructure.setData(atmDao.deleteAtmById(atmId));
	        	return new ResponseEntity<ResponseStructure<Atm>>(responseStructure,HttpStatus.OK);
	        }else {
	        	throw new AtmIdNotFound();
	        }
	        }
	        public ResponseEntity<ResponseStructure<Atm>> updateAtmById(int oldAtmId,Atm newAtm) {
	        	Atm atm=atmDao.fetchAtmById(oldAtmId);
	        	if(atm!=null) {
	        	responseStructure.setStatusCode(HttpStatus.OK.value());
	        	responseStructure.setMessage("Successfully Atm updated from DB");
	        	responseStructure.setData(atmDao.updateAtmById(oldAtmId, newAtm));
	        	return new ResponseEntity<ResponseStructure<Atm>>(responseStructure,HttpStatus.OK);
	        }else {
	        	throw new AtmIdNotFound();
	        }
	      }
	        public ResponseEntity<ResponseStructureList<Atm>> fetchAllAtm(){
	        	responseStructureList.setStatusCode(HttpStatus.OK.value());
	        	responseStructureList.setMessage("Successfully all Atm fetched from DB");
	        	responseStructureList.setData(atmDao.fetchAllAtm());
	        	return new ResponseEntity<ResponseStructureList<Atm>>(responseStructureList,HttpStatus.OK);
	        }

}
