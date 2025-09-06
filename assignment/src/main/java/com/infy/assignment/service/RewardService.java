package com.infy.assignment.service;

import java.util.List;
import java.util.Map;

import com.infy.assignment.dto.RewardDTO;
import com.infy.assignment.entity.Transaction;


public interface RewardService {
   int calculatePoints(int amount);
   Map<String, Integer> calculateMonthlyRewards(List<Transaction> transactions);
   RewardDTO calculateRewards(int customerId, List<Transaction> transactions);
}
