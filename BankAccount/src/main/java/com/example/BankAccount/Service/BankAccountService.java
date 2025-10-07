package com.example.BankAccount.Service;

import com.example.BankAccount.Model.BankAccount;
import com.example.BankAccount.Repository.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BankAccountService {
    @Autowired
    private BankAccountRepository bankRepo;


    public BankAccount createAccount(BankAccount bankAccount) {
        if (bankAccount.getAccountNumber() == null || bankAccount.getAccountNumber().isEmpty()) {
            throw new RuntimeException("Account number must not be empty");
        }
        return bankRepo.save(bankAccount);
    }

    public BankAccount viewAccountById(long id) {
        return bankRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }
    public BankAccount deposit(long id, double amount) {
        if (amount <= 0) {
            throw new RuntimeException("Deposit amount must be greater than 0");
        }
        BankAccount account = viewAccountById(id);
        if (!account.isActive()) {
            throw new RuntimeException("Account is inactive, deposit not allowed");
        }
        account.setBalance(account.getBalance() + amount);
        return bankRepo.save(account);
    }

    public BankAccount withdraw(long id, double amount) {
        if (amount <= 0) {
            throw new RuntimeException("Withdraw amount must be greater than 0");
        }
        BankAccount account = viewAccountById(id);
        if (!account.isActive()) {
            throw new RuntimeException("Account is inactive, withdrawal not allowed");
        }
        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance!");
        }
        account.setBalance(account.getBalance() - amount);
        return bankRepo.save(account);
    }

    public double checkBalance(long id) {
        BankAccount account = viewAccountById(id);
        return account.getBalance();
    }

    public List<BankAccount> getAllAccounts() {
        return bankRepo.findAll();
    }

    public String deleteAccount(long id) {
        BankAccount account = viewAccountById(id);
        bankRepo.delete(account);
        return "Account with id " + id + " deleted successfully.";
    }
}
