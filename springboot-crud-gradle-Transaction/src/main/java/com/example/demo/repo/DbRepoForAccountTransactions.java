package com.example.demo.repo;

import com.example.demo.dtos.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DbRepoForAccountTransactions extends JpaRepository<Account,String> {
}
