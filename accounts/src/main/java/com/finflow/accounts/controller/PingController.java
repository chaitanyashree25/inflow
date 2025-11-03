package com.finflow.accounts.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class PingController {

    @GetMapping("/ping")
    public String ping(){
        return "accounts-ok";
    }
}
