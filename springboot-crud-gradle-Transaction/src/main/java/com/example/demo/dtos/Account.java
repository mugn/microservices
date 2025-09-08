package com.example.demo.dtos;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;

@Entity
@Component

public class Account {
    @Id
    private String accNo;
    private double balance;
    private String transactionType;

    public Account(String accNo, double balance, String transactionType) {
        this.accNo = accNo;
        this.balance = balance;
        this.transactionType = transactionType;
    }

    public String getTransactionType() {
        return transactionType;
    }
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public Account() {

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
