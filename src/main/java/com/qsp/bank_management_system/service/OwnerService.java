package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.BankDao;
import com.qsp.bank_management_system.dao.OwnerDao;
import com.qsp.bank_management_system.dto.Bank;
import com.qsp.bank_management_system.dto.Owner;
import com.qsp.bank_management_system.exception.BankIdNotFound;
import com.qsp.bank_management_system.exception.OwnerIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class OwnerService {
	  @Autowired
	  OwnerDao ownerDao;
	  @Autowired
	  ResponseStructure<Owner> responseStructure;
	  @Autowired
	  ResponseStructureList<Owner> responseStructureList;
	  @Autowired
	  BankDao bankDao;
	  
	  public ResponseEntity<ResponseStructure<Owner>> saveOwner(Owner owner) {
		  responseStructure.setStatusCode(HttpStatus.CREATED.value());
		  responseStructure.setMessage("Successfully owner inserted to DB");
		  responseStructure.setData(ownerDao.saveOwner(owner));
		  return new ResponseEntity<ResponseStructure<Owner>>(responseStructure,HttpStatus.CREATED);
	  }
	  public ResponseEntity<ResponseStructure<Owner>> fetchOwnerById(int ownerId) {
		  Owner owner=ownerDao.fetchOwnerById(ownerId);
		  if(owner!=null) {
		  responseStructure.setStatusCode(HttpStatus.FOUND.value());
		  responseStructure.setMessage("Successfully owner fetched from DB");
		  responseStructure.setData(ownerDao.fetchOwnerById(ownerId));
		  return new ResponseEntity<ResponseStructure<Owner>>(responseStructure,HttpStatus.FOUND);
	  }else {
		  throw new OwnerIdNotFound();
	  }
	  }
	  public ResponseEntity<ResponseStructure<Owner>> deleteOwnerById(int ownerId) {
		  Owner owner=ownerDao.fetchOwnerById(ownerId);
		  if(owner!=null) {
		  responseStructure.setStatusCode(HttpStatus.OK.value());
		  responseStructure.setMessage("Successfully owner deleted from DB");
		  responseStructure.setData(ownerDao.deleteOwnerbyId(ownerId));
		  return new ResponseEntity<ResponseStructure<Owner>>(responseStructure,HttpStatus.OK);
	  }else {
		  throw new OwnerIdNotFound();
	  }
	  }
	  public ResponseEntity<ResponseStructure<Owner>> updateOwnerById(int oldOwnerId,Owner newOwner) {
		  Owner owner=ownerDao.fetchOwnerById(oldOwnerId);
		  if(owner!=null) {
		  responseStructure.setStatusCode(HttpStatus.OK.value());
		  responseStructure.setMessage("Successfully owner updated from DB");
		  responseStructure.setData(ownerDao.updateOwnerById(oldOwnerId, newOwner));
	     return new ResponseEntity<ResponseStructure<Owner>>(responseStructure,HttpStatus.OK);
	  }else {
		  throw new OwnerIdNotFound();
	  }
	  }
	  public ResponseEntity<ResponseStructureList<Owner>> fetchAllOwner() {
		    responseStructureList.setStatusCode(HttpStatus.OK.value());
		    responseStructureList.setMessage("Successfully all Owner fetched from DB");
		    responseStructureList.setData(ownerDao.fetchAllOwner());
		    return new ResponseEntity<ResponseStructureList<Owner>>(responseStructureList, HttpStatus.OK);
		}

	  
	  public ResponseEntity<ResponseStructure<Owner>> addExistingBankToExistingOwner(int bankId,int ownerId) {
		  Bank bank = bankDao.fetchBankById(bankId);
		  Owner owner=ownerDao.fetchOwnerById(ownerId);
		  if(bank != null && owner != null) {
		  responseStructure.setStatusCode(HttpStatus.OK.value());
		  responseStructure.setMessage("Successsfully add Existing Bank to Existing Owner");
		  responseStructure.setData(ownerDao.addExistingBankToExistingOwner(bankId, ownerId));
		  return new ResponseEntity<ResponseStructure<Owner>>(responseStructure,HttpStatus.OK);
		  }else {
			   if(bank !=null) {
				   throw new OwnerIdNotFound();
			   }throw new BankIdNotFound();
		  }
	  }
}
