package com.finflow.accounts.controller;

import com.finflow.accounts.model.Balance;
import com.finflow.accounts.service.BalanceService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping("/api/accounts/balances")
public class BalancerController {

    private final BalanceService balanceService;

    public BalancerController(BalanceService balanceService){
        this.balanceService = balanceService;
    }

    @GetMapping("/{merchantId}")
    public Balance getBalance(@PathVariable UUID merchantId){
        return balanceService.getBalanceByMerchant(merchantId);
    }

    public Balance saveOrUpdateBalance(@RequestBody Map<String, Object> body){
        UUID merchantId = UUID.fromString(
                body.get("merchantId").toString()
        );
        long amountMinor = ((Number) body.get("amountMinor")).longValue();
        return balanceService.saveOrUpdateBalance(merchantId,amountMinor);
    }
}
