package com.infy.assignment.repository;
import java.time.YearMonth;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infy.assignment.entity.Reward;


@Repository
public interface RewardRepository extends JpaRepository<Reward, Long> {

   // all rewards for a specific customer
   List<Reward> findByCustomerId(String customerId);

   //all rewards for a specific month
   List<Reward> findByRewardMonth(YearMonth rewardMonth);

   //rewards for a customer in a specific month
   List<Reward> findByCustomerIdAndRewardMonth(String customerId, YearMonth rewardMonth);

}
