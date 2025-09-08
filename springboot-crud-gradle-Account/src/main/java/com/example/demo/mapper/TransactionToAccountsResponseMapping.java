package com.example.demo.mapper;

import com.example.demo.dtos.Account;
import com.example.demo.dtos.TransactionResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class TransactionToAccountsResponseMapping {

    private Account account = new Account();

    public List<Account> mapAccountToAccount(List<TransactionResponseDTO> transactions) {
        List<Account> accountlist = transactions.stream()
                .map(tx -> new Account(tx.getAccNo(), tx.getBalance()))
                .collect(Collectors.toList());
        return accountlist;
    }


    public Account mapTransactionsToAccounts(TransactionResponseDTO response) {
        account.setAccNo(response.getAccNo());
        account.setBalance(response.getBalance());
        return account;
    }
}
