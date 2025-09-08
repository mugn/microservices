package com.example.demo.controller;

import com.example.demo.dtos.Account;
//import com.example.demo.dtos.TrasactionEntity;
//import com.example.demo.repo.TransactionRepository;
import com.example.demo.services.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class AccountsController {

    @Autowired
    private TransactionService transactionService;


    //    @Autowired
//    private TransactionRepository transactionRepository;
    @Value("${my.configserver.url}")
    private String configServerUrl;
    @Value("${common.message}")
    private String messageComingFromRemoreApplicationFileThroughSpringCloudConfigServer;

    @GetMapping("/getConfigServermsg")
    public String printConfigServermsg() {
        return messageComingFromRemoreApplicationFileThroughSpringCloudConfigServer;
    }

    @GetMapping("/getConfigServerMessage")
    public String printConfigServerUrl() {
        System.out.println("Config Server URL: " + configServerUrl);
        return configServerUrl;
    }

    @GetMapping("/getAccounts")
    public ResponseEntity<List<Account>> fetchAllAccounts() {
        List<Account> accounts = transactionService.findAllAccounts( );

        return accounts.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(accounts);
        //using optional below
//        return Optional.of(transactionService.findAllAccounts())
//                .filter(list -> !list.isEmpty())
//                .map(ResponseEntity::ok)
//                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @GetMapping("/getAccountByAccountId/{accId}")
    public ResponseEntity<Account> fetchAccountsByAccountId(@PathVariable String accId) {
        Account account = transactionService.findAccountByAccountId(accId);
        return ResponseEntity.ok(account);
    }


    @PutMapping("/makeTransaction/{transactionType}")
    public String updateBalance(@RequestBody Account account, @PathVariable String transactionType) {

        if ("DEPOSIT".equalsIgnoreCase(transactionType)) {
            transactionService.depositBalance(account.getAccNo(), account.getBalance());
        } else if (("WITHDRAW".equalsIgnoreCase(transactionType))) {
            transactionService.withdrawBalance(account.getAccNo(), account.getBalance());
        }

        return "balance updated";
    }

    @PostMapping("/addAccount") //use this as add account as well pls :)
    public Account addBalance(@RequestBody Account account) {
        transactionService.addBalance(account.getAccNo(), account.getBalance(), account.getTransactionType());
        System.out.println( "balance updated");
        return account;
    }

//    @GetMapping("/alltransactionForAcc")
//    public List<TrasactionEntity> allTransactionForAcc(@RequestParam String accNo) {
//        return transactionService.finfAllTransactions(accNo);
//    }
//

}
