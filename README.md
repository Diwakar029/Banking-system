# Online Banking System

## 🚀 Overview
A backend application built using Spring Boot that simulates core banking operations like account management, fund transfer, and transaction tracking.

## 🛠️ Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

## 📌 Features
- Create Account
- Deposit & Withdraw Money
- Fund Transfer (Transactional)
- Transaction History Tracking
- Input Validation
- Global Exception Handling

## 🔗 API Endpoints

| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /accounts | Create account |
| GET | /accounts | Get all accounts |
| GET | /accounts/{id} | Get account |
| PUT | /accounts/deposit/{id}?amount= | Deposit |
| PUT | /accounts/withdraw/{id}?amount= | Withdraw |
| PUT | /accounts/transfer?fromId=&toId=&amount= | Transfer |
| GET | /transactions/{accountId} | Transaction history |

## ⚙️ How to Run
1. Clone repo
2. Configure MySQL
3. Run application
4. Test using Postman