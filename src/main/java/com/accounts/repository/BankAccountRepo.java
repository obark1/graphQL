package com.accounts.repository;

import com.accounts.entity.BankAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepo extends JpaRepository<BankAccountEntity, Long> {
}
