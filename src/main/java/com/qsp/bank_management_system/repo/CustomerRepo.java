package com.qsp.bank_management_system.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.bank_management_system.dto.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer>{

}
