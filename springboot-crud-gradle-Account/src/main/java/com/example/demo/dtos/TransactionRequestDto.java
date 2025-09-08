package com.example.demo.dtos;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;

@Entity
@Component

public class TransactionRequestDto {
    @Id
    private String accNo;
    private double balance;
    private String transactionType;
    private String transactionDate;


    public TransactionRequestDto(String accNo, double balance, String transactionType, String transactionDate) {
        this.accNo = accNo;
        this.balance = balance;
        this.transactionType = transactionType;
        this.transactionDate = transactionDate;
    }

    public TransactionRequestDto() {

    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }


    public String getAccNo() {
        return accNo;
    }

    public void setAccNo(String accNo) {
        this.accNo = accNo;
    }


}
