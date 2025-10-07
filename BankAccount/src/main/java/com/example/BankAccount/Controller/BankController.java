package com.example.BankAccount.Controller;

import com.example.BankAccount.Model.BankAccount;
import com.example.BankAccount.Service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class BankController {

    @Autowired
    private BankAccountService bankAccountService;

    @PreAuthorize("hasRole('USER') or hasRole('BANKER')")
    @PostMapping("/create")
    public BankAccount createAccount(@RequestBody BankAccount bankAccount) {
        return bankAccountService.createAccount(bankAccount);
    }

    @PreAuthorize("hasRole('USER') or hasRole('BANKER')")
    @GetMapping("/view/{id}")
    public BankAccount viewAccountById(@PathVariable long id) {
        return bankAccountService.viewAccountById(id);
    }

    @PreAuthorize("hasRole('USER')")
    @PutMapping("/deposit/{id}")
    public BankAccount depositMoney(@PathVariable long id, @RequestBody Double amount){
        return bankAccountService.deposit(id, amount);
    }

    @PreAuthorize("hasRole('USER')")
    @PutMapping("/withdraw/{id}")
    public BankAccount withdrawMoney(@PathVariable long id, @RequestBody Double amount){
        return bankAccountService.withdraw(id, amount);
    }

    @PreAuthorize("hasRole('USER') or hasRole('BANKER')")
    @GetMapping("/balance/{id}")
    public String checkBalance(@PathVariable("id") long id) {
        double balance = bankAccountService.checkBalance(id);
        return "Current balance for account " + id + " is: " + balance;
    }
}