package com.example.banking.controller;

import com.example.banking.model.Transaction;
import com.example.banking.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionRepository repo;

    @GetMapping("/{accountId}")
    public List<Transaction>getTransactions(@PathVariable Long accountId){
        return repo.findByAccountId(accountId);

    }

}
