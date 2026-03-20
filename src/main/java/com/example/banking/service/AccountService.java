package com.example.banking.service;

import com.example.banking.model.*;
import com.example.banking.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;


import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repo;

    @Autowired
    private TransactionRepository transactionRepo;

    public Account createAccount(Account account){
        return repo.save(account);
    }
    public List<Account>getAllAccounts(){
        return repo.findAll();
    }
    public Account getAccountById(Long id){
        return repo.findById(id)
                .orElseThrow(()->new RuntimeException("Account not found"));
    }


    public Account deposit(Long id, double amount){
        Account account = repo.findById(id)
                .orElseThrow(()-> new RuntimeException("Account not found"));
        account.setBalance(account.getBalance()+amount);

        Transaction tx = new Transaction();
        tx.setType("DEPOSIT");
        tx.setAmount(amount);
        tx.setDate(LocalDateTime.now());
        tx.setAccount(account);

        transactionRepo.save(tx);

        return repo.save(account);

    }

    public Account withdraw(Long id, double amount){
        Account account = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        Transaction tx = new Transaction();
        tx.setType("WITHDRAW");
        tx.setAmount(amount);
        tx.setDate(LocalDateTime.now());
        tx.setAccount(account);

        transactionRepo.save(tx);

        return repo.save(account);


    }
    @Transactional
    public void transfer(Long fromId, Long toId, double amount) {

        Account fromAccount = repo.findById(fromId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Account toAccount = repo.findById(toId)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        // Check balance
        if (fromAccount.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Deduct from sender
        fromAccount.setBalance(fromAccount.getBalance() - amount);

        // Add to receiver
        toAccount.setBalance(toAccount.getBalance() + amount);

        // Save both
        repo.save(fromAccount);
        repo.save(toAccount);

        // Save transaction (sender)
        Transaction tx1 = new Transaction();
        tx1.setType("TRANSFER_SENT");
        tx1.setAmount(amount);
        tx1.setDate(LocalDateTime.now());
        tx1.setAccount(fromAccount);
        transactionRepo.save(tx1);

        // Save transaction (receiver)
        Transaction tx2 = new Transaction();
        tx2.setType("TRANSFER_RECEIVED");
        tx2.setAmount(amount);
        tx2.setDate(LocalDateTime.now());
        tx2.setAccount(toAccount);
        transactionRepo.save(tx2);
    }


}
