package com.finflow.accounts.service;

import com.finflow.accounts.dto.BalanceDto;
import com.finflow.accounts.model.Balance;
import com.finflow.accounts.repository.BalanceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;


import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
public class BalanceService {

    private final BalanceRepository balanceRepository;

    public BalanceService(BalanceRepository balanceRepository){
        this.balanceRepository = balanceRepository;
    }

    public List<BalanceDto> getBalanceByMerchantId(@PathVariable UUID merchantId) {
        Optional<Balance> opt = balanceRepository.findById(merchantId);
        return opt.map(b -> List.of(new BalanceDto(b.getMerchantId(),b.getAmountMinor())))
                .orElseGet(List::of);
    }



    @Transactional
    public Balance saveOrUpdateBalance(Balance balance) throws IllegalAccessException {
        if(balance == null || balance.getMerchantId() == null){
            throw new IllegalAccessException("merchant is required");
        }

        return balanceRepository.findById(balance.getMerchantId())
                .map(existing -> {
                    existing.setAmountMinor(balance.getAmountMinor());
                    existing.setUpdatedAt(Instant.now());
                    return balanceRepository.save(existing);
                })
                .orElseGet(() -> {
                    balance.setUpdatedAt(Instant.now());
                    return balanceRepository.save(balance);
                });
    }

}
