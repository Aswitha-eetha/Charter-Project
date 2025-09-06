package com.infy.assignment.service;
import java.time.Month;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.infy.assignment.dto.RewardDTO;
import com.infy.assignment.entity.MonthlyReward;
import com.infy.assignment.entity.Transaction;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class RewardServiceImpl implements RewardService {

   @Override
   public int calculatePoints(int amount) {
            if(amount<=50) {
              return 0;
        }else if(amount<=100) {
              return amount-50;
        }else {
               return (amount-100)*2+50;
        }
   }

   @Override
   public Map<String, Integer> calculateMonthlyRewards(List<Transaction> transactions) {
       Map<String, Integer> monthlyRewards = new HashMap<>();
       for (Transaction tx : transactions) {
           String key = tx.getCustomer().getCustomerId() + "-" + tx.getDate().getMonth();
           monthlyRewards.put(key, monthlyRewards.getOrDefault(key, 0) + calculatePoints((int)tx.getAmount()));
       }
       return monthlyRewards;
   }
   

   @Override
   public RewardDTO calculateRewards(int customerId, List<Transaction> transactions) {
       Map<Month, Integer> monthlyPoints = new HashMap<>();
       int totalPoints = 0;

       for (Transaction tx : transactions) {
           if (!(tx.getCustomer().getCustomerId() == customerId)) continue;

           Month month = tx.getDate().getMonth();
           int points = calculatePoints((int) tx.getAmount());

           monthlyPoints.put(month, monthlyPoints.getOrDefault(month, 0) + points);
           totalPoints += points;
       }

       List<MonthlyReward> monthlyRewards = monthlyPoints.entrySet().stream()
           .map(entry -> new MonthlyReward(entry.getKey().name(), entry.getValue()))
           .collect(Collectors.toList());

       return new RewardDTO(customerId, monthlyRewards, totalPoints);
   }
}