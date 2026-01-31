package com.qsp.bank_management_system.dto;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Card {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private int cardId;
	private String cardType;
	private String cardName;
	private String cardNumber;
	private int cardCvv;
	private Date cardEpiry;
	public int getCardId() {
		return cardId;
	}
	public void setCardId(int cardId) {
		this.cardId = cardId;
	}
	public String getCardType() {
		return cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
	public String getCardName() {
		return cardName;
	}
	public void setCardName(String cardName) {
		this.cardName = cardName;
	}
	public String getCardNumber() {
		return cardNumber;
	}
	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}
	public int getCardCvv() {
		return cardCvv;
	}
	public void setCardCvv(int cardCvv) {
		this.cardCvv = cardCvv;
	}
	public Date getCardEpiry() {
		return cardEpiry;
	}
	public void setCardEpiry(Date cardEpiry) {
		this.cardEpiry = cardEpiry;
	}
	
	

}
