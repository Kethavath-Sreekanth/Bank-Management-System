package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.AddressDao;
import com.qsp.bank_management_system.dto.Address;
import com.qsp.bank_management_system.dto.Atm;
import com.qsp.bank_management_system.exception.AddressIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class AddressService {
	
	      @Autowired
	      AddressDao addressDao;
	      @Autowired
	      ResponseStructure<Address> responseStructure;
	      @Autowired
	      ResponseStructureList<Address> responseStructureList;
	      
	      public ResponseEntity<ResponseStructure<Address>> saveAddress(Address address) {
	    	  responseStructure.setStatusCode(HttpStatus.CREATED.value());
	    	  responseStructure.setMessage("Successfully Address inserted to DB");
	    	  responseStructure.setData(addressDao.saveAddress(address));
	    	  return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.CREATED);
	      }
	      public ResponseEntity<ResponseStructure<Address>> fetchAddressById(int addressId) {
	    	  Address address=addressDao.fetchAddressById(addressId);
	    	  if(address!=null) {
	    	  responseStructure.setStatusCode(HttpStatus.FOUND.value());
	    	  responseStructure.setMessage("Successfully Address fetched from DB");
	    	  responseStructure.setData(addressDao.fetchAddressById(addressId));
	    	  return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.FOUND);
	      }else {
	    	  throw new AddressIdNotFound();
	      }
	      }
	      public ResponseEntity<ResponseStructure<Address>> deleteAddressById(int addressId) {
	    	  Address address=addressDao.fetchAddressById(addressId);
	    	  if(address!=null) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully Address Deleted from DB");
	    	  responseStructure.setData(addressDao.deleteAddressById(addressId));
	    	  return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.OK);
	      }else {
	    	  throw new AddressIdNotFound();
	      }
	      }
	      public ResponseEntity<ResponseStructure<Address>> updateAddressById(int oldAddressId,Address newAddress) {
	    	  Address address=addressDao.fetchAddressById(oldAddressId);
	    	  if(address!=null) {
	    	  responseStructure.setStatusCode(HttpStatus.OK.value());
	    	  responseStructure.setMessage("Successfully Address updated from DB");
	    	  responseStructure.setData(addressDao.updateAddressById(oldAddressId, newAddress));
	    	  return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.OK);
	      }else {
	    	  throw new AddressIdNotFound();
	      }
	    }
	      public ResponseEntity<ResponseStructureList<Address>> fetchAllAddress(){
	    	  responseStructureList.setStatusCode(HttpStatus.OK.value());
	    	  responseStructureList.setMessage("Successfully all address fetched from DB");
	    	  responseStructureList.setData(addressDao.fetchAllAddress());
	    	  return new ResponseEntity<ResponseStructureList<Address>>(responseStructureList,HttpStatus.OK);
	      }
	      
	      

}
