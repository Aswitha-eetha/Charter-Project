package com.infy.assignment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.infy.assignment.entity.Transaction;


@Repository
public interface TransactionRepository extends JpaRepository<Transaction, String> {

   List<Transaction> findAll();

   List<Transaction> findByCustomerId(String customerId);
}