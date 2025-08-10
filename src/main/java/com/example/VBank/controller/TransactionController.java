package com.example.VBank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.VBank.entity.Transaction;
import com.example.VBank.entity.User;
import com.example.VBank.service.TransactionService;
import com.example.VBank.service.UserService;

@Controller
@RequestMapping("/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @Autowired
    private UserService userService;

    @GetMapping("/transact")
    public String viewUsers(Model model){
        model.addAttribute("customers", userService.getAllUser());
        return "transact";
    }

    @GetMapping("/transactForm/{accNumber}")
    public String showTransactionForm(@PathVariable("accNumber") String accNumber, Model model){
        User user = userService.getUserByAccNumber(accNumber);
        model.addAttribute("user",user);
        return "transaction-form";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam String accNumber, @RequestParam Double amount, RedirectAttributes redirectAttributes){
        User user = userService.getUserByAccNumber(accNumber);
        transactionService.deposit(user, amount);

        redirectAttributes.addFlashAttribute("message","Rs. " + amount + " Deposited Successfully to Acc no. : " + accNumber);
        return "redirect:/transactions/transact";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String accNumber, @RequestParam Double amount, RedirectAttributes redirectAttributes){
        User user = userService.getUserByAccNumber(accNumber);
        boolean success = transactionService.withdraw(user, amount);

        if(success){
            redirectAttributes.addFlashAttribute("message","Rs. " + amount + " withdrwan successfully by Acc No. : " + accNumber);
        }else{
            redirectAttributes.addFlashAttribute("error","Insufficient Balance for Withdrawal.");
        }

        return "redirect:/transactions/transact";
    }

    @GetMapping("/sendMoneyForm")
    public String showSendMoneyForm(){
        // if(recAccNumber != null && !recAccNumber.isBlank()){
        //     User reciever = userService.getUserByAccNumber(recAccNumber);
        //     if(reciever != null){
        //         model.addAttribute("recieverName",reciever.getName());
        //     }else{
        //         model.addAttribute("recieverNotFound", true);
        //     }
        // }
        // model.addAttribute("recieverAccNumber",recAccNumber);
        return "send-money";
    }

    @PostMapping("/sendMoney")
    public String sendMoney(@RequestParam String sendAccNumber, @RequestParam String recAccNumber,Double amount, RedirectAttributes redirectAttributes){
        try {
            transactionService.sendMoney(sendAccNumber, recAccNumber, amount);
            redirectAttributes.addFlashAttribute("message","Money sent Successfully from Account No. " + sendAccNumber + " to " + recAccNumber);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/userList";
    }

    @GetMapping("/history/{accNumber}")
    public String viewHistory(@PathVariable String accNumber, Model model){
        User user = userService.getUserByAccNumber(accNumber);
        List<Transaction> transactions = transactionService.getTransactiosByUser(user);
        model.addAttribute("transactions", transactions);
        model.addAttribute("user", user);
        return "transaction-history";
    }
}
