package com.example.banking.controller;

import com.example.banking.model.Account;
import com.example.banking.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping
    public Account createAccount(@Valid @RequestBody Account account){
        return service.createAccount(account);
    }
    @GetMapping
    public List<Account>getAllAccounts(){
        return service.getAllAccounts();
    }
    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id){
        return service.getAccountById(id);
    }
    @PutMapping("/deposit/{id}")
    public Account deposit(@PathVariable Long id, @RequestParam double amount) {
        return service.deposit(id, amount);
    }
    @PutMapping("/withdraw/{id}")
    public Account withdraw(@PathVariable Long id, @RequestParam double amount) {
        return service.withdraw(id, amount);
    }
    @PutMapping("/transfer")
    public String transfer(
            @RequestParam Long fromId,
            @RequestParam Long toId,
            @RequestParam double amount) {

        service.transfer(fromId, toId, amount);
        return "Transfer successful";
    }


}
