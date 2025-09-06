package com.infy.assignment.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransactionDTO {
   private String transactionId;
   private int customerId;
   private int amount;
   private LocalDate date;
}
