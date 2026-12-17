# 🏦 Bank Account & ATM Simulation System

<p align="center">
  <strong>A Console-Based Banking Application Using Core Java</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-orange?logo=openjdk" alt="Java 25">
  <img src="https://img.shields.io/badge/IDE-IntelliJ%20IDEA-blue?logo=intellijidea" alt="IntelliJ IDEA">
  <img src="https://img.shields.io/badge/Project-ATM%20Simulation-success" alt="ATM Simulation">
  <img src="https://img.shields.io/badge/Status-Completed-brightgreen" alt="Completed">
</p>

---

## 📌 About The Project

The **Bank Account & ATM Simulation System** is a beginner-friendly Java console application developed using Core Java and Object-Oriented Programming (OOP) concepts.

This application simulates basic ATM operations, allowing users to create bank accounts, deposit money, withdraw cash, check their account balance, and view transaction history through an interactive menu-driven interface.

The main objective of this project is to understand how Java concepts are applied to develop a real-world banking application.

---

## ✨ Features

| Feature | Description |
|---|---|
| 🆕 Account Creation | Create a bank account with customer details and initial balance. |
| 💰 Deposit Money | Deposit money into an existing account. |
| 💸 Withdraw Money | Withdraw money with balance validation. |
| 🏦 Check Balance | Display account information and available balance. |
| 📜 Transaction History | View previous deposits and withdrawals with timestamps. |
| ⚠️ Input Validation | Handle invalid inputs and prevent negative transactions. |
| 🔄 Interactive Menu | Navigate through ATM operations using a console menu. |

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Programming Language |
| IntelliJ IDEA | Development Environment |
| ArrayList | Store transaction records |
| Scanner | Accept user input |
| LocalDateTime | Record transaction dates and times |
| Git & GitHub | Version Control and Project Hosting |

---

## 📂 Project Structure

```text
BankATMSystem/
│
├── src/
│   └── bank/
│       ├── Main.java
│       ├── BankAccount.java
│       └── Transaction.java
│
├── .gitignore
└── README.md
```

### 📄 Java Classes Explained

**1. Main.java**
- Contains the main method.
- Displays the ATM menu.
- Accepts user input.
- Controls banking operations using switch-case statements.

**2. BankAccount.java**
- Stores account holder details.
- Manages account balance.
- Implements deposit and withdrawal operations.
- Maintains transaction history.

**3. Transaction.java**
- Stores transaction type.
- Stores transaction amount.
- Records transaction date and time.
- Displays individual transaction details.

---

## 🔄 Application Workflow

```mermaid
flowchart TD
    A([Start Application]) --> B[Display ATM Menu]
    B --> C{Select Operation}

    C -->|1| D[Create Account]
    C -->|2| E[Deposit Money]
    C -->|3| F[Withdraw Money]
    C -->|4| G[Check Balance]
    C -->|5| H[View Transactions]
    C -->|6| I([Exit Application])

    D --> B
    E --> B
    F --> B
    G --> B
    H --> B
```

---

## 💻 Application Preview

### 🏦 ATM Main Menu

```text
================================
         WELCOME TO ATM
================================

1. Create Account
2. Deposit Money
3. Withdraw Money
4. Check Balance
5. Transaction History
6. Exit

Enter Your Choice:
```

### 💰 Deposit Operation

```text
Enter Deposit Amount: 2000

Money Deposited Successfully!

Current Balance: Rs. 7000
```

### 💸 Withdrawal Operation

```text
Enter Withdrawal Amount: 1000

Withdrawal Successful!

Remaining Balance: Rs. 6000
```

### 📜 Transaction History

```text
------ TRANSACTION HISTORY ------

Type: Deposit
Amount: Rs. 2000.0
Date: 2026-12-17T...

-------------------------

Type: Withdrawal
Amount: Rs. 1000.0
Date: 2026-12-17T...

-------------------------
```

*Note: The displayed transaction dates and balances are illustrative examples.*

---

## ▶️ How to Run the Project

### Prerequisites

- Java Development Kit (JDK 17 or above)
- IntelliJ IDEA
- Git (optional)

### Installation Steps

**Step 1: Clone the Repository**

```bash
git clone https://github.com/rachnatelang131-tech/BankATMSystem.git
```

**Step 2: Open the Project**

Open IntelliJ IDEA and select the cloned `BankATMSystem` folder.

**Step 3: Configure JDK**

Configure your installed JDK in IntelliJ IDEA.

**Step 4: Run the Application**

Navigate to:

```text
src/bank/Main.java
```

Right-click and select **Run 'Main.main()'**.

**Step 5: Start Using the ATM**

Follow the menu displayed in the console to perform banking operations.

---

## 🧠 Core Java Concepts Implemented

This project demonstrates practical implementation of
Classes and Objects
Constructors
Encapsulation
Methods
Conditional Statements
Switch Case
Do-While Loop
ArrayList Collection Framework
Exception Handling
Java Date and Time API
User Input Handling

🎯 Learning Outcomes

Through this project, I gained practical experience in:
Understanding Object-Oriented Programming in Java.
Creating and managing multiple Java classes.
Implementing banking operations using methods.
Working with Java Collections.
Managing transaction records.
Handling invalid user inputs.
Building a menu-driven console application.

🚀 Future Enhancements
Multiple user accounts.
PIN-based authentication.
Persistent data storage using files.
Database integration using MySQL.
Account-to-account money transfers.
Improved security and account management.

👩‍💻 Developer

Rachna Telang
GitHub: @rachnatelang131-tech
Project Repository: BankATMSystem

<p align="center">
  ⭐ If you find this project useful, consider giving it a star!
</p>