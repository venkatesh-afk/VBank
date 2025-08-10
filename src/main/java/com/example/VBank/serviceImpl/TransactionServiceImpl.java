package com.example.VBank.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.VBank.entity.Transaction;
import com.example.VBank.entity.User;
import com.example.VBank.repository.TransactionRepository;
import com.example.VBank.repository.UserRepository;
import com.example.VBank.service.TransactionService;

@Service
public class TransactionServiceImpl implements TransactionService {
    
    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Transaction deposit(User user, Double amount) {
        user.setBalance(user.getBalance()+amount);
        userRepository.save(user);

        Transaction txn = new Transaction("DEPOSIT",amount,LocalDateTime.now(),null, user);
        return transactionRepository.save(txn);
    }

    @Override
    public boolean withdraw(User user, Double amount) {
        if(user.getBalance() < amount){
            return false;
        }else{
            user.setBalance(user.getBalance() - amount);
            userRepository.save(user);
            Transaction txn = new Transaction("WITHDRAW", amount, LocalDateTime.now(),null, user);
            transactionRepository.save(txn);
            return true;
        }
    }

    @Override
    public List<Transaction> getTransactiosByUser(User user) {
        return transactionRepository.findByUser(user);
    }

    @Override
    public void sendMoney(String sendAccNumber, String recAccNumber, Double amount) {
        if(amount <= 0){
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        User sender = userRepository.findByAccNumber(sendAccNumber);
        User reciever = userRepository.findByAccNumber(recAccNumber);

        if(sender == null || reciever == null){
            throw new IllegalArgumentException("Invalid Sender or Reciever Account");
        }

        if(sender.getBalance() < amount){
            throw new IllegalArgumentException("Insufficient Balance");
        }

        sender.setBalance(sender.getBalance() - amount);
        userRepository.save(sender);
        reciever.setBalance(reciever.getBalance() + amount);
        userRepository.save(reciever);

        Transaction senderTxn = new Transaction("SEND", amount, LocalDateTime.now(), "Sent to Acc No. : " + reciever, sender);
        transactionRepository.save(senderTxn);

        Transaction recieverTxn = new Transaction("RECIEVE", amount, LocalDateTime.now(), "Recieved from Acc No. : " + sender, reciever);
        transactionRepository.save(recieverTxn);
    }
    
}
