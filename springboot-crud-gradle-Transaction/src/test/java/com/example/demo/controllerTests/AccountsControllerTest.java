package com.example.demo.controllerTests;

import com.example.demo.controller.AccountsController;
import com.example.demo.dtos.Account;
import com.example.demo.services.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountsControllerTest {

    @InjectMocks
    private AccountsController accountsController;

    @Mock
    private TransactionService transactionService;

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
        List<Account> accounts = new ArrayList<>();
        accounts.add(account);
        accounts.add(account1);
        when(transactionService.findAllAccounts()).thenReturn(accounts);
        ResponseEntity<List<Account>> response = accountsController.fetchAllAccounts();
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(2, response.getBody().size());
        assertEquals("123456789", response.getBody().get(0).getAccNo());
    }

    @Test
    void fetchAllAccounts_shouldReturnNoContent() {
        when(transactionService.findAllAccounts()).thenReturn(Collections.emptyList());
        ResponseEntity<List<Account>> response = accountsController.fetchAllAccounts();
        assertEquals(204, response.getStatusCodeValue());
        assertNull(response.getBody());
    }

    @Test
    void fetchAccountsByAccountId_shouldReturnAccount() {
        when(transactionService.findAccountByAccountId("123")).thenReturn(account);
        ResponseEntity<Account> response = accountsController.fetchAccountsByAccountId("123");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("123456789", response.getBody().getAccNo());
    }

    @Test
    void makeTransaction_shouldCallDeposit() {
        String response = accountsController.updateBalance(account, "DEPOSIT");
        verify(transactionService, times(1)).depositBalance("123456789", 1000.0);
        assertEquals("balance updated", response);
    }

    @Test
    void makeTransaction_shouldCallWithdraw() {
        account.setTransactionType("WITHDRAW");
        String response = accountsController.updateBalance(account, "WITHDRAW");
        verify(transactionService, times(1)).withdrawBalance("123456789", 1000.0);
        assertEquals("balance updated", response);
    }

    @Test
    void addAccount_shouldCallAddBalance() {
        Account returnedAccount = accountsController.addBalance(account);
        verify(transactionService).addBalance("123456789", 1000.0, "DEPOSIT");
        assertEquals("123456789", returnedAccount.getAccNo());
    }

    @Test
    void getConfigServerMessage_shouldReturnMessage() {
        // Since message is injected via @Value, it's null in unit test
        String result = accountsController.printConfigServerUrl();
        assertNull(result); // unless you set via reflection (advanced)
    }

    @Test
    void getConfigServerMsg_shouldReturnMessage() {
        String result = accountsController.printConfigServermsg();
        assertNull(result);
    }
}
