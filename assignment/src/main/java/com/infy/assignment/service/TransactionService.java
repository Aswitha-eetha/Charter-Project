package com.infy.assignment.service;

import java.util.List;

import com.infy.assignment.dto.TransactionDTO;

public interface TransactionService {
 
   List<TransactionDTO> getAllTransactions();
   
   TransactionDTO getTransactionById(String transactionId);
   
   void createTransaction(TransactionDTO transaction);
   
   void deleteTransaction(String transactionId);

   // update an existing transaction
   void updateTransaction(String transactionId, TransactionDTO transaction);

}