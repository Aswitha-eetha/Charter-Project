package com.infy.assignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infy.assignment.dto.TransactionDTO;
import com.infy.assignment.entity.Transaction;
import com.infy.assignment.repository.TransactionRepository;

import jakarta.transaction.Transactional;

import java.util.*;

@Service
@Transactional
public  class TransactionServiceImpl implements TransactionService {

     @Autowired
    TransactionRepository transactionRepository;

   private final Map<String, TransactionDTO> transactionStore = new HashMap<>();

     @Override
     public List<TransactionDTO> getAllTransactions() {
    return new ArrayList<>(transactionStore.values());    
    }
     
     @Override
         public TransactionDTO getTransactionById(String transactionId) {
    	 return transactionStore.get(transactionId);         
  }

     @Override
     public void createTransaction(TransactionDTO transaction) {
        transactionStore.put(transaction.getTransactionId(), transaction);
   }

     @Override
       public void deleteTransaction(String transactionId) {
    	 if (!transactionRepository.existsById(transactionId)) {
             throw new RuntimeException("Transaction not found");
         }
         transactionRepository.deleteById(transactionId);   
     }

    @Override
      public void updateTransaction(String transactionId, TransactionDTO transaction) {
   
   Transaction existingTransaction = transactionRepository.findById(transactionId)
               .orElseThrow(() -> new RuntimeException("Transaction not found"));

       existingTransaction.setAmount(transaction.getAmount());
       existingTransaction.setDate(transaction.getDate());
       existingTransaction.getCustomer().setCustomerId(transaction.getCustomerId());
       
       transactionRepository.save(existingTransaction);
   }
}