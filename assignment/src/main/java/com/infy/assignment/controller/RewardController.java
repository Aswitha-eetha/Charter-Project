
package com.infy.assignment.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.infy.assignment.dto.RewardDTO;
import com.infy.assignment.entity.Transaction;
import com.infy.assignment.repository.TransactionRepository;
import com.infy.assignment.service.RewardService;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

   @Autowired
   private RewardService rewardService;

   @Autowired
   private TransactionRepository transactionRepository;


   @PostMapping("/{customerId}/customer-rewards")
      public RewardDTO getCustomerRewards(
              @PathVariable int customerId,
              @RequestBody List<Transaction> transactions) {
          return rewardService.calculateRewards(customerId, transactions);
      }
   
//  "customerId": 102,
//  "monthlyRewards": [
//    { "month": "JUNE", "points": 100 },
//    { "month": "JULY", "points": 50 },
//    { "month": "AUGUST", "points": 65 }
//  ],
//  "totalPoints": 115



   // monthly rewards for all transactions
   @GetMapping("/monthly")
   public Map<String, Integer> getMonthlyRewards() {
       List<Transaction> transactions = transactionRepository.findAll();
       return rewardService.calculateMonthlyRewards(transactions);
   }
   
   //output
//{
//  "2023-01": 90,
//  "2023-02": 25,
//  "2023-05": 40,
//  "2023-07": 110,
//  "2023-08": 170,
//  "2023-11": 45
//}


   // rewards for a specific customer
   @GetMapping("/monthly/{customerId}")
   public Map<String, Integer> getMonthlyRewardsByCustomer(@PathVariable String customerId) {
       List<Transaction> transactions = transactionRepository.findByCustomerId(customerId);
       return rewardService.calculateMonthlyRewards(transactions);
   }
}