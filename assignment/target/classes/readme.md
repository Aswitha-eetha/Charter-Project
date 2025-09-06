## Customer Rewards Program - WebAPI

## Project Summary

Customer Rewards Program (Spring Boot REST API)

This project implements a Customer Rewards Program for a retailer using Spring Boot. The system calculates reward points for each customer based on their transaction history.

## Reward Rules:

Customers earn 1 point for every dollar spent over $50 in a single transaction.

Customers earn 2 points for every dollar spent over $100 in a single transaction.

Example: A $120 purchase → (2 × $20) + (1 × $50) = 90 points.

## Business Logic

- Reward Points Calculation:
- 2 points for every dollar spent over $100.
- 1 point for every dollar spent between $50 and $100.
- Example: A $120 purchase earns
  → 2 × (120 - 100) + 1 × (100 - 50) = 90 points

## Tech Stack

- Java 17+
- Spring Boot
- Spring Web (RESTful API)
- Lombok (optional for cleaner code)
- GitHub (for version control)

## Features

- RESTful endpoints to:
- Submit and retrieve transactions
- View reward points per customer
- View monthly and total reward summaries
- In-memory dataset (mocked for demonstration)
- Modular and extensible design

## CustomerController

The CustomerController class is a RESTful Spring Boot controller that manages customer-related operations for the rewards program. It exposes endpoints to perform standard CRUD operations on customer data using HTTP methods.

- GET /customers
- GET http://localhost:8080/customers
- output --> [ { "customerId": 101, "name": "Riya", "email": "riya@example.com" }, { "customerId": 102, "name": "Sam", "email": "sam@example.com" } ]

- @GetMapping("/{id}")
- GET http://localhost:8080/customers/101
- output -->{ "customerId": 101, "name": "Sam", "email": "sam@example.com" }

- POST http://localhost:8080/customers
- { "customerId": 103, "name": "Ananya", "email": "ananya@example.com" } Customer updated successfully

- @DeleteMapping("/{id}")
- DELETE http://localhost:8080/customers/101
- output --> Customer deleted successfully

## RewardController Summary

The RewardController class is a Spring Boot REST controller responsible for calculating and retrieving customer reward points based on transaction history. It provides endpoints to compute both total and monthly rewards for individual customers and across all transactions.

- @PostMapping("/{customerId}/customer-rewards")
- POST http://localhost:8080/api/rewards/101/customer-rewards
- output--> "customerId": 102, "monthlyRewards": [ { "month": "JUNE", "points": 100 }, { "month": "JULY", "points": 50 }, { "month": "AUGUST", "points": 65 } ], "totalPoints": 115

- @GetMapping("/monthly")
- GET http://localhost:8080/api/rewards/monthly
- output--> //{ // "2023-01": 90, // "2023-02": 25, // "2023-03": 40, // "2023-04": 110, //}

- @GetMapping("/monthly/{customerId}")
- URL Path: /api/rewards/monthly/{customerId}
- output--> { "2025-06": 45, "2025-07": 90, "2025-08": 120 }

## TransactionController Summary

The TransactionController class is a Spring Boot REST controller that manages customer transaction records. It provides endpoints to retrieve, update, and delete transactions, supporting the reward calculation system.

- GET http://localhost:8080/transactions
- output -->[ { "transactionId": 1, "customerId": 101, "amount": 120.0, "transactionDate": "2025-08-01" }, { "transactionId": 2, "customerId": 102, "amount": 75.0, "transactionDate": "2025-08-15" } ]

- @GetMapping("/{id}")
- GET http://localhost:8080/transactions/1
- output --> { "transactionId": 1, "customerId": 101, "amount": 120.0, "transactionDate": "2025-08-01" }

- @DeleteMapping("/{transactionId}")
- DELETE http://localhost:8080/transactions/1 Deletes a transaction by its ID. Returns: HTTP 204 No Content on success

- @PutMapping("/{transactionId}")
- PUT http://localhost:8080/transactions/1
- output --> { "transactionId": 1, "customerId": 101, "amount": 150, "transactionDate": "2025-08-20" }
- HTTP 200 OK with the updated TransactionDTO.

## Test Structure

Located under src/test/java:

Package: com.infy.homework CustomerTest.java RewardTest.java TransactionTest.java

## Sample Dataset

The application uses a mock dataset of customer transactions over a 3-month period to demonstrate the reward calculation logic. Example: