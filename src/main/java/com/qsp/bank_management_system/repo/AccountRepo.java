package com.qsp.bank_management_system.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.bank_management_system.dto.Account;

public interface AccountRepo extends JpaRepository<Account, Integer>{

}
