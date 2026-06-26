# 🏦 Console Banking System (Java)

A professional **Console-Based Banking System** developed in **Java** using **Object-Oriented Programming (OOP)** principles. This project simulates the core functionalities of an ATM banking system and demonstrates clean architecture, modular design, and backend development practices.

## 🚀 Features

- 🔐 Secure PIN Authentication
- 💰 Deposit Money
- 💸 Withdraw Money
- 🔄 Fund Transfer Between Accounts
- 💳 Balance Inquiry
- 📜 Transaction History
- 📄 Mini Statement
- 🔑 Change PIN
- 🆔 Automatic Transaction ID Generation
- 📝 Audit Logging
- 👥 Multiple Bank Account Support
- ❌ Input Validation
- 🏗️ Layered Project Architecture

---

# 📂 Project Structure

```
ATM_Interface
│
├── src
│   ├── atm
│   │   └── ATM.java
│   │
│   ├── constants
│   │   └── Messages.java
│   │
│   ├── model
│   │   ├── BankAccount.java
│   │   └── Transaction.java
│   │
│   ├── service
│   │   └── BankService.java
│   │
│   ├── util
│   │   ├── AuditLogger.java
│   │   ├── ReceiptGenerator.java
│   │   └── TransactionIdGenerator.java
│   │
│   └── Main.java
│
├── audit.log
└── README.md
```

---

# 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- File Handling
- Java Time API
- Eclipse IDE
- Git
- GitHub

---

# 💻 Functionalities

### User Authentication

- Login using Account Number and PIN
- Limited Login Attempts
- Account Lock Notification

### Banking Operations

- Deposit Money
- Withdraw Money
- Transfer Money
- Check Account Balance

### Transaction Management

- Automatic Transaction ID Generation
- Transaction History
- Mini Statement
- Transaction Recording

### Security Features

- PIN Verification
- PIN Change
- Audit Logging
- Input Validation

---

# 🧱 OOP Concepts Used

- Classes & Objects
- Encapsulation
- Constructors
- Method Abstraction
- Composition
- Collections (ArrayList & HashMap)
- Modular Programming

---

# 📸 Sample Console Output

```
====================================
      WELCOME TO ATM SYSTEM
====================================

Enter Account Number : 1001
Enter PIN : ****

Login Successful.

============= ATM MENU =============

1. Deposit
2. Withdraw
3. Check Balance
4. Transfer Money
5. Transaction History
6. Mini Statement
7. Change PIN
8. Exit
```

---

# 📈 Future Enhancements

- Database Integration (MySQL/PostgreSQL)
- JDBC Implementation
- User Registration
- Admin Panel
- Interest Calculation
- Account Types
- Loan Management
- PDF Receipt Generation
- Email Notifications
- Spring Boot REST API
- Web-Based Frontend
- Unit Testing (JUnit)

---

# ▶️ How to Run

1. Clone the repository

```bash
git clone https://github.com/maazkhan872/Console-Banking-System-Java.git
```

2. Open the project in Eclipse.

3. Run:

```
Main.java
```

4. Login using sample accounts.

---

# 👤 Sample Accounts

| Account Number | PIN | Holder |
|---------------|-----|---------|
| 1001 | 1234 | Maaz Khan |
| 1002 | 4321 | Fatima Ahmed |
| 1003 | 1111 | Sara Khan |

---

# 📚 Learning Outcomes

This project demonstrates practical implementation of:

- Java Programming
- OOP Principles
- Collections Framework
- File Handling
- Console Application Development
- Layered Architecture
- Git & GitHub Workflow
- Clean Code Practices

---

# 🤝 Contributing

Contributions, suggestions, and improvements are welcome.

Feel free to fork the repository and submit a pull request.

---

# 📄 License

This project is developed for learning and portfolio purposes.

---

## ⭐ If you found this project useful, don't forget to give it a Star!
