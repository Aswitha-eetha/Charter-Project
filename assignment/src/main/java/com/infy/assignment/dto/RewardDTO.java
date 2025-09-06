package com.infy.assignment.dto;

import java.time.YearMonth;
import java.util.List;
import com.infy.assignment.entity.MonthlyReward;
import lombok.Data;

@Data
public class RewardDTO {

   private Long id;
   private int customerId;
   private YearMonth rewardMonth;
   private int points;
   private List<MonthlyReward> monthlyRewards;
   private int totalPoints;

       public RewardDTO(Long id, int customerId, YearMonth rewardMonth, int points, List<MonthlyReward> monthlyRewards,
		int totalPoints) {
	super();
	this.id = id;
	this.customerId = customerId;
	this.rewardMonth = rewardMonth;
	this.points = points;
	this.monthlyRewards = monthlyRewards;
	this.totalPoints = totalPoints;
}

	   public RewardDTO(int customerId, List<MonthlyReward> monthlyRewards, int totalPoints) {
		super();
		this.customerId = customerId;
		this.monthlyRewards = monthlyRewards;
		this.totalPoints = totalPoints;
	   }
}
