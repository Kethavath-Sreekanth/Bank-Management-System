package com.qsp.bank_management_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.bank_management_system.dto.Atm;
import com.qsp.bank_management_system.service.AtmService;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

@RestController
public class AtmController {
	
	 @Autowired
	 AtmService atmService;   
	@PostMapping("/saveAtm")
	public ResponseEntity<ResponseStructure<Atm>> saveAtm(@RequestBody Atm atm) {
    	return atmService.saveAtm(atm);
    }
	@GetMapping("/fetchAtmById")
    public ResponseEntity<ResponseStructure<Atm>> fetchAtmById(@RequestParam int atmId) {
    	return atmService.fetchAtmById(atmId);
    }
	@DeleteMapping("/deleteAtmById")
    public ResponseEntity<ResponseStructure<Atm>> deleteAtmById(@RequestParam int atmId) {
    	return atmService.deleteAtmById(atmId);
    }
	@PutMapping("/updateAtmById")
    public ResponseEntity<ResponseStructure<Atm>> updateAtmById(@RequestParam int oldAtmId,@RequestBody Atm newAtm) {
    	return atmService.updateAtmById(oldAtmId, newAtm);
    }
	@GetMapping("/fetchAllAtm")
    public ResponseEntity<ResponseStructureList<Atm>> fetchAllAtm() {
    	return atmService.fetchAllAtm();
    }


}
