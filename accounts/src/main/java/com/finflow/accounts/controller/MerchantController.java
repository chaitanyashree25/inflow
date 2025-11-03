package com.finflow.accounts.controller;

import com.finflow.accounts.dto.MerchantDto;
import com.finflow.accounts.model.Merchant;
import com.finflow.accounts.repository.MerchantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/accounts/merchants")
public class MerchantController {

    private final MerchantRepository merchantRepository;

    @Autowired
    public MerchantController(MerchantRepository merchantRepository){
        this.merchantRepository = merchantRepository;
    }

    @PostMapping
    public void saveMerchant(@RequestBody MerchantDto merchantDto){
        Merchant merchant = new Merchant();
        merchant.setId(UUID.randomUUID());
        merchant.setName(merchantDto.getName());
        merchantRepository.save(merchant);
    }

    @GetMapping
    public List<MerchantDto> getAllMerchant(){
        return merchantRepository.findAll().stream().map(m -> new MerchantDto(
                m.getId(),
                m.getName()
        )).collect(Collectors.toList());
    }
}
