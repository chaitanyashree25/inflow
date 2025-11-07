package com.finflow.accounts.controller;


import com.finflow.accounts.model.Merchant;
import com.finflow.accounts.service.MerchantService;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts/merchants")
public class MerchantController {

    private final MerchantService merchantService;

    public MerchantController(MerchantService merchantService){
        this.merchantService = merchantService;
    }

    @PostMapping
    public Merchant createMerchant(@RequestBody Map<String, String> body){
        String name = body.get("name");
        return merchantService.createMerchant(name);
    }

    @GetMapping
    public List<Merchant> getAllMerchant(){
        return merchantService.getAllMerchant();
    }
}
