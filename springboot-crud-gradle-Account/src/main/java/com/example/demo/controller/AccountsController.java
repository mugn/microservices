package com.example.demo.controller;

import com.example.demo.dtos.Account;
import com.example.demo.dtos.TransactionRequestDto;
import com.example.demo.dtos.TransactionResponseDTO;
import com.example.demo.mapper.TransactionToAccountsResponseMapping;
import com.example.demo.services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountsController {

    @Autowired
    private AccountService accountService;

    @PutMapping("/updateBalance")
    public String updateBalance(@RequestBody Account account) {
        accountService.updateBalance(account.getAccNo(), account.getBalance());
        return "balance updated";
    }

    @GetMapping("/getBalance")
    public String getBalance(@RequestBody Account account) {
        accountService.updateBalance(account.getAccNo(), account.getBalance());
        return "balance updated";
    }

    @GetMapping("/communicateToTransactionsMS")
    public Mono<String> callMSB() {
        // Calls MS-B and returns its response
        return accountService.getMsgFromTransactionsService();
    }

    //below example of Circuit Breaker Design Pattern
    @GetMapping("/circuitBreakerApi")
     public Mono<String> circuitBreaker() {
        // Calls MS-B and returns its response
        return accountService.circuitBreakerApi();
    }

    @GetMapping("/getAccountsFromTransactionsService")
    public Mono<List<Account>> getAccountFromTransactionsService() {
        List<TransactionResponseDTO> accountsListFromTransactionService = accountService.getAccountFromTransactionsService();
        TransactionToAccountsResponseMapping transaction = new TransactionToAccountsResponseMapping();
        List<Account> accountsList = transaction.mapAccountToAccount(accountsListFromTransactionService);
        System.out.println("accountsListFromTransactionService: " + accountsList);
        //return (Mono<List<Account>>) accountsList; //And you're trying to cast a List<Account> to a Mono<List<Account>>, which is completely invalid. You can't cast a regular object to a reactive type — they are fundamentally different.
        return Mono.just(accountsList);
    }

    @PostMapping("/addAmtOrAccToTransactionsSvc")
    public ResponseEntity<Account> addingAccOrAmountToTransactionsSvc(@RequestBody TransactionRequestDto requestDto) {
        return  ResponseEntity.ok().body( accountService.createTransaction(requestDto)); //accountTyPE null yeil karan to set nahi kelela trasanction svc mdhe
//        return ResponseEntity.ok()
//                .contentType(MediaType.APPLICATION_JSON) // 👈 Ensure correct content type
//                .body(accountService.createTransaction(requestDto));
    }


}
