//package com.example.demo.controllerTests;
//
//import com.example.demo.controller.AccountsController;
//import com.example.demo.dtos.Account;
//import com.example.demo.services.TransactionService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.beans.factory.annotation.Autowired;
//
//import java.util.Arrays;
//import java.util.Collections;
//
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//@WebMvcTest(AccountsController.class)
//public class AccountsControllerClassTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private TransactionService transactionService;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    private Account dummyAccount;
//
//    @BeforeEach
//    void setUp() {
//        dummyAccount = new Account();
//        dummyAccount.setAccNo("123");
//        dummyAccount.setBalance(1000.0);
//        dummyAccount.setTransactionType("DEPOSIT");
//    }
//
//    @Test
//    void testGetAccounts_whenAccountsExist_shouldReturnList() throws Exception {
//        when(transactionService.findAllAccounts()).thenReturn(Arrays.asList(dummyAccount));
//
//        mockMvc.perform(get("/transactions/getAccounts"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].accNo").value("123"));
//    }
//
//    @Test
//    void testGetAccounts_whenEmpty_shouldReturnNoContent() throws Exception {
//        when(transactionService.findAllAccounts()).thenReturn(Collections.emptyList());
//
//        mockMvc.perform(get("/transactions/getAccounts"))
//                .andExpect(status().isNoContent());
//    }
//
//    @Test
//    void testGetAccountById_shouldReturnAccount() throws Exception {
//        when(transactionService.findAccountByAccountId("123")).thenReturn(dummyAccount);
//
//        mockMvc.perform(get("/transactions/getAccountByAccountId/123"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.accNo").value("123"));
//    }
//
//    @Test
//    void testMakeTransaction_deposit() throws Exception {
//        mockMvc.perform(put("/transactions/makeTransaction/DEPOSIT")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(dummyAccount)))
//                .andExpect(status().isOk())
//                .andExpect(content().string("balance updated"));
//
//        verify(transactionService, times(1)).depositBalance("123", 1000.0);
//    }
//
//    @Test
//    void testMakeTransaction_withdraw() throws Exception {
//        dummyAccount.setTransactionType("WITHDRAW");
//
//        mockMvc.perform(put("/transactions/makeTransaction/WITHDRAW")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(dummyAccount)))
//                .andExpect(status().isOk())
//                .andExpect(content().string("balance updated"));
//
//        verify(transactionService, times(1)).withdrawBalance("123", 1000.0);
//    }
//
//    @Test
//    void testAddAccount_shouldReturnAccount() throws Exception {
//        mockMvc.perform(post("/transactions/addAccount")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(dummyAccount)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.accNo").value("123"));
//
//        verify(transactionService).addBalance("123", 1000.0, "DEPOSIT");
//    }
//
//    @Test
//    void testGetConfigServerMessage_shouldReturnMessage() throws Exception {
//        mockMvc.perform(get("/transactions/getConfigServerMessage"))
//                .andExpect(status().isOk());
//        // NOTE: If you want to mock configServerUrl, it needs @TestPropertySource or @DynamicPropertySource
//    }
//
//    @Test
//    void testGetConfigServerMsg_shouldReturnMsg() throws Exception {
//        mockMvc.perform(get("/transactions/getConfigServermsg"))
//                .andExpect(status().isOk());
//        // Same note as above
//    }
//}
