# Mini Wallet – Software Engineering Practice

## 1. Overview

Mini Wallet is a Java Spring Boot application that processes account transfers from CSV files, validates transactions, calculates fees, updates balances, and reports rejected transfers.

A REST API was also implemented as the stretch task.

## 2. Technologies
- Java 17
- Spring Boot
- Maven
- Spring Web
- JUnit 5
- CSV

## 3. How to Run

**Prerequisite:** Java 17 or later.

Navigate to the Backend folder:

```bash
cd Backend
```

Start the application:

```bash
.\mvnw.cmd spring-boot:run
```

Run tests:

```bash
.\mvnw.cmd test
```

The application processes the CSV files on startup and displays final balances, total fees, and rejected transfers.

## 4. Assumptions

- All amounts are whole numbers in Rwandan francs (RWF).
- Account numbers are unique.
- CSV files contain valid headers and correctly formatted records.
- Transfers are processed in the exact order provided because each successful transfer can affect subsequent balances.
- Transfers of 10,000 RWF or less are free; transfers above this amount incur a 1% fee, rounded down.
- The sender must have enough balance to cover both the transfer amount and the fee.
- Rejected transfers do not affect account balances or total fees.
- Balances are stored in memory and reset to the original CSV values when the application restarts.

## 5. Possible Improvements

With more time, I would:

- **Database:** Integrate PostgreSQL to persist accounts, balances, and transaction history.
- **Security:** Add Spring Security, authentication, authorization, and secure handling of customer information.
- **Frontend:** Build a React interface for viewing balances and making transfers.
- **Testing:** Add more tests for edge cases, invalid requests, and concurrent transfers.
- **Deployment:** Use Docker and GitHub Actions for automated testing and deployment.