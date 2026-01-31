package com.qsp.bank_management_system.dto;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Branch {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	      private int branchId;
	      private String branchName;
	      private String branchEmail;
	      private long branchPhone;
	      private String branchIFSC;
	      @OneToOne(cascade = CascadeType.ALL)
	      private Address address;
	      @OneToOne(cascade = CascadeType.ALL)
	      private Manager manager;
	      @OneToOne(cascade = CascadeType.ALL)
	      private Atm atm;
	      @OneToMany(cascade = CascadeType.ALL)
	      private List<Customer> customer;
	      @OneToMany(cascade = CascadeType.ALL)
		  private List<Employee> employee;
	      
		public List<Employee> getEmployee() {
			return employee;
		}
		public void setEmployee(List<Employee> employee) {
			this.employee = employee;
		}
		public List<Customer> getCustomer() {
			return customer;
		}
		public void setCustomer(List<Customer> customer) {
			this.customer = customer;
		}
		public Atm getAtm() {
			return atm;
		}
		public void setAtm(Atm atm) {
			this.atm = atm;
		}
		public Manager getManager() {
			return manager;
		}
		public void setManager(Manager manager) {
			this.manager = manager;
		}
		public Address getAddress() {
			return address;
		}
		public void setAddress(Address address) {
			this.address = address;
		}
		public int getBranchId() {
			return branchId;
		}
		public void setBranchId(int branchId) {
			this.branchId = branchId;
		}
		public String getBranchName() {
			return branchName;
		}
		public void setBranchName(String branchName) {
			this.branchName = branchName;
		}
		public String getBranchEmail() {
			return branchEmail;
		}
		public void setBranchEmail(String branchEmail) {
			this.branchEmail = branchEmail;
		}
		public long getBranchPhone() {
			return branchPhone;
		}
		public void setBranchPhone(long branchPhone) {
			this.branchPhone = branchPhone;
		}
		public String getBranchIFSC() {
			return branchIFSC;
		}
		public void setBranchIFSC(String branchIFSC) {
			this.branchIFSC = branchIFSC;
		}
	      
	      

}
