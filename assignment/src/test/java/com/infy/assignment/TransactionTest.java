package com.infy.assignment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.infy.assignment.dto.TransactionDTO;
import com.infy.assignment.service.TransactionServiceImpl;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

public class TransactionTest {

   private TransactionServiceImpl transactionService;

   @BeforeEach
   public void setUp() {
       transactionService = new TransactionServiceImpl();
   }

   @Test
   public void testCreateTransactionAndGetById() {
       TransactionDTO transaction = new TransactionDTO("01", 1, 100,LocalDate.now());
       transactionService.createTransaction(transaction);

       TransactionDTO result = transactionService.getTransactionById("01");
       assertNotNull(result);
       assertEquals("01", result.getTransactionId());
       assertEquals(1, result.getCustomerId());
       assertEquals(100.0, result.getAmount());
   }

   @Test
   public void testGetAllTransactions() {
       TransactionDTO txn1 = new TransactionDTO("01", 1, 100,LocalDate.now());
       TransactionDTO txn2 = new TransactionDTO("02", 2, 200,LocalDate.now());

       transactionService.createTransaction(txn1);
       transactionService.createTransaction(txn2);

       List<TransactionDTO> transactions = transactionService.getAllTransactions();
       assertEquals(2, transactions.size());
       assertTrue(transactions.contains(txn1));
       assertTrue(transactions.contains(txn2));
   }

   @Test
   public void testGetTransactionById_NotFound() {
       TransactionDTO result = transactionService.getTransactionById("NON_EXISTENT");
       assertNull(result);
   }
}
 