package com.qsp.bank_management_system.dto;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Loan {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int loanId;
	private String loanName;
	private double loanAmount;
	private double loanInterest;
	private Date loanIssueDate;
	public int getLoanId() {
		return loanId;
	}
	public void setLoanId(int loanId) {
		this.loanId = loanId;
	}
	public String getLoanName() {
		return loanName;
	}
	public void setLoanName(String loanName) {
		this.loanName = loanName;
	}
	public double getLoanAmount() {
		return loanAmount;
	}
	public void setLoanAmount(double loanAmount) {
		this.loanAmount = loanAmount;
	}
	public double getLoanInterest() {
		return loanInterest;
	}
	public void setLoanInterest(double loanInterest) {
		this.loanInterest = loanInterest;
	}
	public Date getLoanIssueDate() {
		return loanIssueDate;
	}
	public void setLoanIssueDate(Date loanIssueDate) {
		this.loanIssueDate = loanIssueDate;
	}
	
	

}
