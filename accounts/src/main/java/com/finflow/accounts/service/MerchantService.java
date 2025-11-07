package com.finflow.accounts.service;

import com.finflow.accounts.model.Merchant;
import com.finflow.accounts.repository.MerchantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public MerchantService(MerchantRepository merchantRepository){
        this.merchantRepository = merchantRepository;
    }

    public Merchant createMerchant(String name){
        Merchant merchant = new Merchant(UUID.randomUUID(),name);
         return merchantRepository.save(merchant);
    }

    public List<Merchant> getAllMerchant(){
        return merchantRepository.findAll();
    }
    
}
