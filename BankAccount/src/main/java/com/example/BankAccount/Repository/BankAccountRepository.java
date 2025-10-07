package com.example.BankAccount.Repository;

import com.example.BankAccount.Model.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount ,Long> {
}
