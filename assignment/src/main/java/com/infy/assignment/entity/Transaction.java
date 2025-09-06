package com.infy.assignment.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Transaction {
   @Id
   private String transactionId;

   private int amount;
   private LocalDate date;

   @ManyToOne
   @JoinColumn(name = "customer_id")
   private Customer customer;


  public Transaction(String transactionId, Customer customer, int amount, LocalDate date) {
   this.transactionId = transactionId;
   this.customer = customer;
   this.amount = amount;
   this.date = date;
}    
}
 