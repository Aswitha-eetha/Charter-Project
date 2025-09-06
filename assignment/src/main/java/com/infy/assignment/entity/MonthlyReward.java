package com.infy.assignment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyReward {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int monthId;

   private String month;
   private int monthlyPoints;

   @ManyToOne
   @JoinColumn(name = "customer_id")
   private Customer customer;

   public MonthlyReward(String month, int monthlyPoints) {
	super();
	this.month = month;
	this.monthlyPoints = monthlyPoints;
   }
}
