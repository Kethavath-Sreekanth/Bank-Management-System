package com.qsp.bank_management_system.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Atm {
@Id 
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int atmId;
	private double minCapacity;
	private double maxCapacity;
	private String atmType;
	public int getAtmId() {
		return atmId;
	}
	public void setAtmId(int atmId) {
		this.atmId = atmId;
	}
	public double getMinCapacity() {
		return minCapacity;
	}
	public void setMinCapacity(double minCapacity) {
		this.minCapacity = minCapacity;
	}
	public double getMaxCapacity() {
		return maxCapacity;
	}
	public void setMaxCapacity(double maxCapacity) {
		this.maxCapacity = maxCapacity;
	}
	public String getAtmType() {
		return atmType;
	}
	public void setAtmType(String atmType) {
		this.atmType = atmType;
	}
	
	

}
