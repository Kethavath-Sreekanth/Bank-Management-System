package com.qsp.bank_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.bank_management_system.dto.Card;
import com.qsp.bank_management_system.service.CardService;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@RestController
public class CardController {
	@Autowired
	CardService cardService;
	 @PostMapping("/saveCard")
	 public ResponseEntity<ResponseStructure<Card>> saveCard(@RequestBody Card card) {
  	   return cardService.saveCard(card);
     }
	 @GetMapping("/fetchCardById")
     public ResponseEntity<ResponseStructure<Card>> fetchCardById(@RequestParam int cardId) {
  	   return cardService.fetchCardById(cardId);
     }
	 @DeleteMapping("/deleteCardById")
     public ResponseEntity<ResponseStructure<Card>> deleteCardById(@RequestParam int cardId) {
  	   return cardService.deleteCardById(cardId);   
     }
	 @PutMapping("/updateCardById")
     public ResponseEntity<ResponseStructure<Card>> updateCardById(@RequestParam int oldCardId,@RequestBody Card newCard) {
  	   return cardService.updateCardById(oldCardId, newCard);
     }
	 @GetMapping("/fetchAllCard")
     public ResponseEntity<ResponseStructureList<Card>> fetchAllCard(){
  	   return cardService.fetchAllCard();
     }

}
