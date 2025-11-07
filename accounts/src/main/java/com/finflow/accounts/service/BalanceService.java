package com.finflow.accounts.service;

import com.finflow.accounts.model.Balance;
import com.finflow.accounts.repository.BalanceRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class BalanceService {

    private final BalanceRepository balanceRepository;

    public BalanceService(BalanceRepository balanceRepository){
        this.balanceRepository = balanceRepository;
    }

    public Balance getBalanceByMerchant(UUID merchantId){
        return balanceRepository.findById(merchantId).orElse(null);
    }

    public Balance saveOrUpdateBalance(UUID merchantId, long amountMinor){
        return balanceRepository.findById(merchantId)
                .map(existing -> {
                    existing.setAmountMinor(amountMinor);
                    existing.setUpdatedAt(Instant.now());
                    return balanceRepository.save(existing);
                })
                .orElseGet(() -> {
                    Balance newBalance = new Balance(merchantId,amountMinor);
                    return  balanceRepository.save(newBalance);
                });
    }
}
