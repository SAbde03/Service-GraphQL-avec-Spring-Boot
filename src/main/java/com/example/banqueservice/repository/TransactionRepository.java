package com.example.banqueservice.repository;

import com.example.banqueservice.entity.Compte;
import com.example.banqueservice.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByCompte(Compte compte);
}
