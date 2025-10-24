# CardApp — Secure Cardholder Management System

CardApp is a simple full-stack Java Spring Boot application that allows users to save and search cardholder information securely.  
It was developed as part of the Neurocom Junior Java Developer Technical Assignment.

---

## Features

- Add cardholder details including cardholder name and PAN (Primary Account Number)
- Search cards by their last 4 digits
- Secure storage using AES encryption for PANs
- Masked card numbers displayed to users (e.g., **** **** 1234)
- Input validation for card number format and name fields
- Simple HTML frontend for adding and searching card data
- In-memory H2 database for quick setup and testing

---

## Architecture Overview

| Layer | Description |
|--------|-------------|
| **Controller** | Handles API requests and sends responses |
| **Service** | Contains the core logic for encryption, masking, and validation |
| **Repository** | Manages communication with the database using Spring Data JPA |
| **Model** | Represents the `Card` entity mapped to the database |
| **DTOs** | Used to structure input (requests) and output (responses) cleanly |

---

## Security Design

| Area | Implementation |
|-------|----------------|
| **PAN Encryption** | AES/GCM/NoPadding implemented in `CryptoService` |
| **Key Management** | Key loaded from `application.properties` using Spring’s `@Value` annotation |
| **Data Storage** | PANs are encrypted before being stored; last 4 digits stored separately for search |
| **Data Display** | Only masked PANs are returned in API responses |
| **Validation** | Enforced using annotations like `@NotBlank` and `@Pattern` |

**Example of Stored Data**

| Field | Example |
|--------|----------|
| cardholder_name | Arry |
| encrypted_pan | `abCDEfGhijkLmn123...` |
| last4 | 5678 |

---

## Database Structure

**Table: `cards`**

| Column | Type | Description |
|---------|------|-------------|
| id | BIGINT | Primary key |
| cardholder_name | VARCHAR | Name of the cardholder |
| encrypted_pan | VARCHAR(512) | AES-encrypted PAN |
| last4 | CHAR(4) | Last 4 digits for searching |
| created_time | TIMESTAMP | Time of record creation |

**Database:** H2 (in-memory)  
**JDBC URL:** `jdbc:h2:mem:cardsdb`  
**Console URL:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

---

## Setup Instructions

### 1. Requirements
- Java 17 or later
- Maven (bundled with IntelliJ IDEA)
- IntelliJ IDEA or VS Code

### 2. Running the Application
If the project was downloaded as a zip file, extract it and open it in IntelliJ.

In the terminal or IntelliJ Run panel:
```bash
mvn spring-boot:run
