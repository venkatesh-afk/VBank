package com.example.VBank.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.VBank.entity.Transaction;

import java.util.List;

import com.example.VBank.entity.User;


public interface TransactionRepository extends JpaRepository<Transaction, Long>{
    List<Transaction> findByUser(User user);
}
