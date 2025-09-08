package com.example.demo.services;

import com.example.demo.dtos.Account;
import com.example.demo.dtos.TransactionRequestDto;
import com.example.demo.dtos.TransactionResponseDTO;
import com.example.demo.mapper.TransactionToAccountsResponseMapping;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;


@Service
public class AccountService {
    @Autowired
    public Account acc;
    private final RestClient restClient;
    private final WebClient webClient;

    public AccountService(RestClient restClient, WebClient webClient) {
        this.restClient = restClient;
        this.webClient = webClient;
    }

    public String updateBalance(String accNo, double amount) {
        acc.setBalance(amount);
        return "balance updated";
    }

    public Mono<String> getMsgFromTransactionsService() {
        return webClient.get()
                .uri("/transactions/getConfigServermsg") // Appended to base URL
                .retrieve()       // Initiate request
                .bodyToMono(String.class); // Convert response to Mono<String> return type response cha transaction call madhun
    }

    public List<TransactionResponseDTO> getAccountFromTransactionsService() {//1st insert some accounts using trancations service then call this
        return webClient.get()
                .uri("/transactions/getAccounts") // Appended to base URL
                .retrieve()       // Initiate request
                .bodyToFlux(TransactionResponseDTO.class)//return tpype response cha
                .collectList().block(); // Converts Flux<T> → Mono<List<T>> MUGDHA because not a single object so not just bodyToMono ani .block add ke keka karan return type mono naye
    }

    public Account createTransaction(TransactionRequestDto request) {
        TransactionResponseDTO response =  restClient.post()
                .uri("/transactions/addAccount")
                .body(request)
                .retrieve()
                .body(TransactionResponseDTO.class);
        TransactionToAccountsResponseMapping transaction = new TransactionToAccountsResponseMapping(); //he mi ugach extra ekaly direct TransactioResponse return kela asta pn mapping wadhwayala mpper use karayla
        System.out.println("__________________________________"+transaction.mapTransactionsToAccounts(response).getAccountType());
        Account account =  transaction.mapTransactionsToAccounts(response);
        return account;
    }

    @CircuitBreaker(name = "transactionSvcNameSameInPropertiesFile", fallbackMethod = "fallbackAccount")
    public Mono<String> circuitBreakerApi() {
        return webClient.get()
                .uri("/transactions/getConfigServermsg") // Appended to base URL
                .retrieve()// Initiate request
                .onStatus(
                        status -> status.isError(), //  lambda instead of static method ref::WebClient may not throw an exception immediately — it might handle the failure differently (like a WebClientResponseException, or fail silently
                        response -> Mono.error(new RuntimeException("Downstream service returned error"))
                )//resillence4j work navta hot bcz webCLient
                .bodyToMono(String.class);
    }
    // Fallback method must match the original method's signature + Throwable at the end //manually not but internally it'll be called from circuitBreaker
    public Mono<String> fallbackAccount(Throwable ex) {
        System.out.println("Fallback triggered due to: " + ex.getMessage());
        return Mono.just("We are calling fallback method as transactionsService is failing or down"); // Return default string
    }

    //FOR LIST RESPONS EIN ABOVE WE WOULD HV USED BELOW WAY
//    public List<TransactionResponseDTO> createTransactions(TransactionRequestDTO request) {
//        return restClient.post()
//                .uri("/api/transactions")
//                .body(request)
//                .retrieve()
//                .body(new ParameterizedTypeReference<List<TransactionResponseDTO>>() {});
//    }
}
