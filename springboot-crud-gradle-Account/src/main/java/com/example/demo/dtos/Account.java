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
    private String accountType;

    public Account(String accNo, double balance, String accountType) {
        this.accNo = accNo;
        this.balance = balance;
        this.accountType = accountType;
    }
    public Account() {

    }
    public Account(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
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
