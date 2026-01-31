package com.qsp.bank_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.bank_management_system.dao.CardDao;
import com.qsp.bank_management_system.dto.Card;
import com.qsp.bank_management_system.dto.Customer;
import com.qsp.bank_management_system.dto.Employee;
import com.qsp.bank_management_system.exception.CardIdNotFound;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@Service
public class CardService {
	
	    @Autowired
	    CardDao cardDao;
	    @Autowired
	    ResponseStructure<Card> responseStructure;
	    @Autowired
	    ResponseStructureList<Card> responseStructureList;
	    
	    public ResponseEntity<ResponseStructure<Card>> saveCard(Card card) {
	    	responseStructure.setStatusCode(HttpStatus.CREATED.value());
	    	responseStructure.setMessage("Successfully Card inserted to DB");
	    	responseStructure.setData(cardDao.saveCard(card));
	    	return new ResponseEntity<ResponseStructure<Card>>(responseStructure,HttpStatus.CREATED);
	    }
	    public ResponseEntity<ResponseStructure<Card>> fetchCardById(int cardId) {
	    	Card card=cardDao.fetchCardById(cardId);
	    	if(card!=null) {
	    	responseStructure.setStatusCode(HttpStatus.FOUND.value());
	    	responseStructure.setMessage("Successfully Card fetched from DB");
	    	responseStructure.setData(cardDao.fetchCardById(cardId));
	    	return new ResponseEntity<ResponseStructure<Card>>(responseStructure,HttpStatus.FOUND);
	    }else {
	    	throw new CardIdNotFound();
	     }
	  }
	    public ResponseEntity<ResponseStructure<Card>> deleteCardById(int cardId) {
	    	Card card=cardDao.fetchCardById(cardId);
	    	if(card!=null) {
	    	responseStructure.setStatusCode(HttpStatus.OK.value());
	    	responseStructure.setMessage("Successfully Card deleted from DB");
	    	responseStructure.setData(cardDao.deleteCardById(cardId));
	    	return new ResponseEntity<ResponseStructure<Card>>(responseStructure,HttpStatus.OK);
	    }else {
	    	throw new CardIdNotFound();
	    }
	    }
	    public ResponseEntity<ResponseStructure<Card>> updateCardById(int oldCardId,Card newCard) {
	    	Card card=cardDao.fetchCardById(oldCardId);
	    	if(card!=null) {
	    	responseStructure.setStatusCode(HttpStatus.OK.value());
	    	responseStructure.setMessage("Successfully Card Updated from DB");
	    	responseStructure.setData(cardDao.updateCardById(oldCardId, newCard));
	    	return new ResponseEntity<ResponseStructure<Card>>(responseStructure,HttpStatus.OK);
	    }else {
	    	throw new CardIdNotFound();
	     }
	  }
	    public ResponseEntity<ResponseStructureList<Card>> fetchAllCard(){
	    	responseStructureList.setStatusCode(HttpStatus.OK.value());
	    	responseStructureList.setMessage("Successfully all Card Fetched from DB");
	    	responseStructureList.setData(cardDao.fetchAllCard());
	    	return new ResponseEntity<ResponseStructureList<Card>>(responseStructureList,HttpStatus.OK);
	    }

}
