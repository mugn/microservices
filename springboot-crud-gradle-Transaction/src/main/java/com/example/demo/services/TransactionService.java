package com.example.demo.services;

import com.example.demo.dtos.Account;
//import com.example.demo.dtos.TrasactionEntity;
import com.example.demo.repo.DbRepoForAccountTransactions;
//import com.example.demo.repo.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class TransactionService {
    @Autowired
    public Account acc;
    @Autowired
    private DbRepoForAccountTransactions dbRepoForAccountTransactions;
//    @Autowired
//    private TransactionRepository transactionRepository;

    public String depositBalance(String accNoOfUser, double amount) {
        if (dbRepoForAccountTransactions.findById(accNoOfUser).isPresent()) {
            acc.setBalance(acc.getBalance() + amount);
        }
        return "balance updated";
    }

    public String withdrawBalance(String accNoOfUser, double amount) {
        if (dbRepoForAccountTransactions.findById(accNoOfUser).isPresent()) {
            acc.setBalance(acc.getBalance() - amount);
        }
        return "balance updated";
    }

    public void addBalance(String accNo, double balance, String transactionType) {
        acc.setAccNo(accNo);
        acc.setTransactionType(transactionType);
        acc.setBalance(acc.getBalance() + balance);
        dbRepoForAccountTransactions.save(acc);
    }

    public List<Account> findAllAccounts() {
        return dbRepoForAccountTransactions.findAll();
    }

    public Account findAccountByAccountId(String accNo) {
        return dbRepoForAccountTransactions.findById(accNo).orElse(null);
    }

//    public List<TrasactionEntity> finfAllTransactions(String accNo) {
//        return   transactionRepository.findByAccNo(accNo);
//    }
}
