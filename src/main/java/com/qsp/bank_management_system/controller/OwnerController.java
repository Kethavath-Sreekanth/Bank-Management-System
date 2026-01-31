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

import com.qsp.bank_management_system.dto.Owner;
import com.qsp.bank_management_system.service.OwnerService;
import com.qsp.bank_management_system.util.ResponseStructure;
import com.qsp.bank_management_system.util.ResponseStructureList;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class OwnerController {
	
	@Autowired
	OwnerService ownerService;
	
	@Operation(summary = "save Owner", description = "API to save the Owner")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Owner successfully saved"),
			@ApiResponse(responseCode = "404", description = "owner not found in db") })
	
	
	
	 @PostMapping("/saveOwner")
	 public  ResponseEntity<ResponseStructure<Owner>> saveOwner(@RequestBody Owner owner) {
		 return ownerService.saveOwner(owner);
	 }
	
	@Operation(summary = "fetch Owner", description = "API to save the Owner")
	@ApiResponses(value = { @ApiResponse(responseCode = "302", description = "Owner successfully fetched"),
			@ApiResponse(responseCode = "404", description = "owner not found in db") })
	
	@GetMapping("/fetchOwnerById")
	 public ResponseEntity<ResponseStructure<Owner>> fetchOwnerById(@RequestParam int ownerId) {
		 return ownerService.fetchOwnerById(ownerId);
	 }
	 @DeleteMapping("/deleteOwnerById")
	 public ResponseEntity<ResponseStructure<Owner>> deleteOwnerById(@RequestParam int ownerId) {
		 return ownerService.deleteOwnerById(ownerId);
	 }
	 @PutMapping("/updateOwnerById")
	 public ResponseEntity<ResponseStructure<Owner>> updateOwnerById(@RequestParam int oldOwnerId,@RequestBody Owner newOwner) {
		 return ownerService.updateOwnerById(oldOwnerId, newOwner);
	 }
	 @GetMapping("/fetchAllOwner")
	 public ResponseEntity<ResponseStructureList<Owner>> fetchAllOwner() {
		 return ownerService.fetchAllOwner();
	 }
	 @PutMapping("/addExistingBankToExistingOwner")
	 public ResponseEntity<ResponseStructure<Owner>> addExistingBankToExistingOwner(@RequestParam int bankId,@RequestParam int ownerId) {
		 return ownerService.addExistingBankToExistingOwner(bankId, ownerId);
	 }
	 

}
