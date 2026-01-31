package com.qsp.bank_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.bank_management_system.dto.Address;
import com.qsp.bank_management_system.dto.Atm;
import com.qsp.bank_management_system.dto.Branch;
import com.qsp.bank_management_system.dto.Customer;
import com.qsp.bank_management_system.dto.Employee;
import com.qsp.bank_management_system.dto.Manager;
import com.qsp.bank_management_system.repo.BranchRepo;

@Repository
public class BranchDao {
	
	      @Autowired
	      BranchRepo branchRepo;
	      
	      @Autowired
	      AddressDao addressDao;
	      
	      @Autowired
	      ManagerDao managerDao;
	      
	      @Autowired
	      AtmDao atmDao;
	      
	      @Autowired
	      CustomerDao customerDao;
	      
	      @Autowired
	      EmployeeDao employeeDao;
	      
	      public Branch saveBranch(Branch branch) {
	    	  return branchRepo.save(branch);
	      }
	      public Branch fetchBranchById(int branchId) {
	    	  Optional<Branch> branch=branchRepo.findById(branchId);
	    	  if(branch.isPresent()) {
	    		  return branch.get();
	    	  }else {
	    		  return null;
	    	  }
	    	//  return branchRepo.findById(branchId).get();
	      }
	      public Branch deleteBranchById(int branchId) {
	    	  Branch branch=fetchBranchById(branchId);
	    	  branchRepo.delete(branch);
	    	  return branch;
	      }
	      public Branch updateBranchById(int oldBranchId,Branch newBranch) {
	    	  newBranch.setBranchId(oldBranchId);
	    	  return branchRepo.save(newBranch); 
	      }
	      public List<Branch> fetchAllBranch(){
	    	  return branchRepo.findAll();
	      }
	      
	      public Branch addExistingAddressToExistingBranch(int addressId,int branchId) {
	    	  Address address=addressDao.fetchAddressById(addressId);
	    	  Branch branch=fetchBranchById(branchId);
	    	  branch.setAddress(address);
	    	  return saveBranch(branch);
	      }
	      public Branch addExistingManagerToExistingBranch(int managerId,int branchId) {
	    	  Manager manager=managerDao.fetchManagerById(managerId);
	    	  Branch branch=fetchBranchById(branchId);
	    	  branch.setManager(manager);
	    	  return saveBranch(branch);
	      }
	      public Branch addExsitingAtmToExistingBranch(int atmId,int branchId) {
	    	  Atm atm=atmDao.fetchAtmById(atmId);
	    	  Branch branch=fetchBranchById(branchId);
	    	  branch.setAtm(atm);
	    	  return saveBranch(branch);
	      }
	      
	      public Branch addExistingBranchToExistingCustomer(int branchId,int customerId) {
	    	  Branch branch=fetchBranchById(branchId);
	    	  Customer customer=customerDao.fetchCustomerById(customerId);
	    	  
	    	  List<Customer> list=branch.getCustomer();
	    	  list.add(customer);
	    	  
	    	  branch.setCustomer(list);
	    	  return saveBranch(branch);
	      }
	public Branch addNewCustomerToExistingBranch(int branchId,Customer newCustomer) {
		Branch branch=fetchBranchById(branchId);
		List<Customer> list=branch.getCustomer();
		list.add(newCustomer);
		branch.setCustomer(list);
		return saveBranch(branch);
	}
	public Branch addExistingBranchToExistingEmployee(int branchId,int employeeId) {
		Branch branch=fetchBranchById(branchId);
		Employee employee=employeeDao.fetchEmployeeById(employeeId);
		List<Employee> list=branch.getEmployee();
		list.add(employee);
		branch.setEmployee(list);
		return saveBranch(branch);
	}
	public Branch addNewEmployeeToExistingBranch(int branchId,Employee newEmployee) {
		Branch branch=fetchBranchById(branchId);
		List<Employee> list=branch.getEmployee();
		list.add(newEmployee);
		branch.setEmployee(list);
		return saveBranch(branch);
	}

}
