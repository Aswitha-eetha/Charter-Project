package com.infy.assignment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.infy.assignment.dto.TransactionDTO;
import com.infy.assignment.service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

   @Autowired
   private TransactionService transactionService;

   @GetMapping
   public List<TransactionDTO> getAllTransactions() {
       return transactionService.getAllTransactions();
   }

   @GetMapping("/{id}")
   public TransactionDTO getTransactionById(@PathVariable("id") String transactionId) {
       return transactionService.getTransactionById(transactionId);
   }
   

   @DeleteMapping("/{transactionId}")
   public ResponseEntity<Void> deleteTransaction(@PathVariable String transactionId) {
       transactionService.deleteTransaction(transactionId);
       return ResponseEntity.noContent().build(); // 204 No Content
   }

   @PutMapping("/{transactionId}")
   public ResponseEntity<TransactionDTO> updateTransaction(
           @PathVariable String transactionId,
           @RequestBody TransactionDTO transactionDTO) {
       transactionService.updateTransaction(transactionId, transactionDTO);
       return ResponseEntity.ok(transactionDTO); // 200 OK with updated data
   }

}
