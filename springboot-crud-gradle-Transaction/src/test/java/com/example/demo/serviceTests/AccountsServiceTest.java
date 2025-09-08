package com.example.demo.serviceTests;

import com.example.demo.dtos.Account;
import com.example.demo.repo.DbRepoForAccountTransactions;
import com.example.demo.services.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AccountsServiceTest {

    @InjectMocks
    private TransactionService transactionService;

    @Mock
    DbRepoForAccountTransactions dbRepoForAccountTransactions;
    private Account account;
    private Account account1;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Initialize mocks
        account = new Account();
        account1 = new Account();
        account.setAccNo("123456789");
        account.setBalance(1000.0);
        account.setTransactionType("DEPOSIT");
        account1.setAccNo("123456789");
        account1.setBalance(1000.0);
        account1.setTransactionType("DEPOSIT");
    }

    @Test
    void fetchAllAccounts_shouldReturnAccountsList() {

    }

    @Test
    void fetchAllAccounts_shouldReturnNoContent() {

    }

}
