package com.finflow.accounts.repository;

import com.finflow.accounts.model.Balance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BalanceRepository  extends JpaRepository<Balance, UUID> {
}
