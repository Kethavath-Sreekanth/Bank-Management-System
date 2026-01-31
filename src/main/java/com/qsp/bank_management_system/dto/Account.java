package com.qsp.bank_management_system.dto;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Account {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int accountId;
    private long accountNumber;
    private String accountType;
    private double minmumbalance;
    @OneToMany(cascade = CascadeType.ALL)
    private List<Card> card;
    
    
	public List<Card> getCard() {
		return card;
	}
	public void setCard(List<Card> card) {
		this.card = card;
	}
	public int getAccountId() {
	return accountId;
}
public void setAccountId(int accountId) {
	this.accountId = accountId;
}
public long getAccountNumber() {
	return accountNumber;
}
public void setAccountNumber(long accountNumber) {
	this.accountNumber = accountNumber;
}
public String getAccountType() {
	return accountType;
}
public void setAccountType(String accountType) {
	this.accountType = accountType;
}
public double getMinmumbalance() {
	return minmumbalance;
}
public void setMinmumbalance(double minmumbalance) {
	this.minmumbalance = minmumbalance;
}
	

}
