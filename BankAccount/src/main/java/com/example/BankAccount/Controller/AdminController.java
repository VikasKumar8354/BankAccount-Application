package com.example.BankAccount.Controller;

import com.example.BankAccount.Service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.example.BankAccount.Model.BankAccount;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired private BankAccountService bankAccountService;

    @PreAuthorize("hasRole('BANKER')")
    @GetMapping("/accounts")
    public List<BankAccount> allAccounts() {
        return bankAccountService.getAllAccounts();
    }

    @PreAuthorize("hasRole('BANKER')")
    @DeleteMapping("/delete/{id}")
    public String deleteAccount(@PathVariable long id) {
        return bankAccountService.deleteAccount(id);
    }
}
