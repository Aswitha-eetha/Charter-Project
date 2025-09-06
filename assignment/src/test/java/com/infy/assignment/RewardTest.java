package com.infy.assignment;

import com.infy.assignment.dto.RewardDTO;
import com.infy.assignment.entity.Customer;
import com.infy.assignment.entity.Transaction;
import com.infy.assignment.service.RewardServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RewardTest {

   @InjectMocks
   private RewardServiceImpl rewardService;

   private Customer customer;

   @BeforeEach
   void setUp() {
       MockitoAnnotations.openMocks(this);
       customer = new Customer(1, "Alice", "alice@example.com");
   }

   @Test
   void testCalculateMonthlyRewards() {
       List<Transaction> transactions = Arrays.asList(
               new Transaction("T1", customer, 120, LocalDate.of(2024, 1, 15)),
               new Transaction("T2", customer, 80, LocalDate.of(2024, 1, 20))
       );

       Map<String, Integer> rewards = rewardService.calculateMonthlyRewards(transactions);
       String key = customer.getCustomerId() + "-JANUARY";

       assertTrue(rewards.containsKey(key));
       assertEquals(90 + 30, rewards.get(key)); // 120 -> 90, 80 -> 30
   }

   @Test
   void testCalculateRewards() {
       List<Transaction> transactions = Arrays.asList(
               new Transaction("T1", customer, 120, LocalDate.of(2024, 1, 15)),
               new Transaction("T2", customer, 80, LocalDate.of(2024, 2, 10))
       );

       RewardDTO rewardDTO = rewardService.calculateRewards(1, transactions);

       assertEquals(2, rewardDTO.getMonthlyRewards().size());
       assertEquals(120, rewardDTO.getTotalPoints());
       assertEquals(1L, rewardDTO.getCustomerId());
   }
   

   @Test
   void testCalculatePoints() {
       assertEquals(0, rewardService.calculatePoints(50));
       assertEquals(25, rewardService.calculatePoints(75));
       assertEquals(90, rewardService.calculatePoints(120));
   }

}
