package com.example.VBank.service;

import java.util.List;

import com.example.VBank.entity.Transaction;
import com.example.VBank.entity.User;

public interface TransactionService {
    Transaction deposit(User user, Double amount);
    boolean withdraw(User user, Double amount);
    List<Transaction> getTransactiosByUser(User user);
    public void sendMoney(String sendAccNumber, String recAccNumber, Double amount);
}
