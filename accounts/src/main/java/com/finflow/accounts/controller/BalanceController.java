package com.finflow.accounts.controller;

import com.finflow.accounts.dto.BalanceDto;
import com.finflow.accounts.model.Balance;
import com.finflow.accounts.service.BalanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/accounts/balances")
public class BalanceController {

    private final BalanceService balanceService;

    public BalanceController(BalanceService balanceService){
        this.balanceService = balanceService;
    }

    @GetMapping("/{merchantId}")
    public List<BalanceDto> getBalanceMerchantId(@PathVariable UUID merchantId){
        return balanceService.getBalanceByMerchantId(merchantId);
    }

    @PostMapping
    public Balance saveOrUpdateBalance(UUID merchantId, @RequestBody Balance balance) throws IllegalAccessException {
        return balanceService.saveOrUpdateBalance(balance);
    }
}
