🏦 Bank Management System

<div align="center">A Desktop Banking Application Built with Java & MySQL

A GUI-based banking system designed to manage customer accounts, authentication, and everyday banking transactions.

<br/>"Java" (https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white)
"MySQL" (https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
"Java Swing" (https://img.shields.io/badge/Java-Swing-ED8B00?style=for-the-badge)
"JDBC" (https://img.shields.io/badge/JDBC-Connectivity-blue?style=for-the-badge)
"IDE" (https://img.shields.io/badge/IDE-IntelliJ-black?style=for-the-badge&logo=intellijidea)

<br/>"Explore Repository" (https://github.com/siddharthtrivedi-dev/Bank-Management-System)
  •  
"Report an Issue" (https://github.com/siddharthtrivedi-dev/Bank-Management-System/issues)

</div>---

📑 Table of Contents

- "Overview" (#-overview)
- "Key Features" (#-key-features)
- "Application Modules" (#-application-modules)
- "Technology Stack" (#-technology-stack)
- "Project Architecture" (#-project-architecture)
- "Getting Started" (#-getting-started)
- "Database Configuration" (#-database-configuration)
- "Dependencies" (#-dependencies)
- "Future Enhancements" (#-future-enhancements)
- "Author" (#-author)

---

📌 Overview

The Bank Management System is a Java desktop application developed using Java Swing and MySQL.

It provides an interactive interface for managing basic banking operations, including customer registration, login authentication, deposits, withdrawals, balance enquiries, and PIN management.

The application uses JDBC (Java Database Connectivity) to communicate with a MySQL database and maintain banking-related records.

The project demonstrates practical implementation of Java GUI development, object-oriented programming, database integration, and event-driven application workflows.

✨ Key Features

<table>
<tr>
<td width="50%">👤 Account Management

- Customer registration
- Multi-step signup process
- Account information management

</td>
<td width="50%">🔐 Authentication

- Login interface
- Card number and PIN authentication
- PIN management

</td>
</tr>
<tr>
<td>💳 Banking Operations

- Cash deposits
- Cash withdrawals
- Fast cash withdrawal

</td>
<td>📊 Account Services

- Balance enquiry
- Mini statement
- Transaction records

</td>
</tr>
</table>🧩 Application Modules

Module| Responsibility
"Login.java"| User authentication
"Signup.java"| Personal information registration
"Signup2.java"| Additional customer details
"Signup3.java"| Account and card details
"Deposit.java"| Deposit transactions
"Withdrawl.java"| Withdrawal operations
"FastCash.java"| Quick cash withdrawal
"BalanceEnquiry.java"| Balance enquiry
"Pin.java"| PIN management
"mini.java"| Mini statement
"main_Class.java"| Application entry point
"Conn.java"| MySQL database connectivity

🛠️ Technology Stack

Technology| Implementation
Java| Core application logic
Java Swing| Desktop GUI
MySQL| Relational database
JDBC| Database communication
JCalendar| Date picker component
IntelliJ IDEA| Development environment

🏗️ Project Architecture

Bank-Management-System
│
├── src/
│   ├── bank/
│   │   └── management/
│   │       └── system/
│   │           ├── Login.java
│   │           ├── Signup.java
│   │           ├── Signup2.java
│   │           ├── Signup3.java
│   │           ├── Deposit.java
│   │           ├── Withdrawl.java
│   │           ├── FastCash.java
│   │           ├── BalanceEnquiry.java
│   │           ├── Pin.java
│   │           ├── mini.java
│   │           ├── main_Class.java
│   │           └── Conn.java
│   │
│   └── icon/
│       └── Application image assets
│
├── lib/
│   ├── jcalendar-tz-1.3.3-4.jar
│   └── mysql-connector-java-8.0.28.jar
│
├── .gitignore
└── README.md

🚀 Getting Started

Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK)
- MySQL Server
- IntelliJ IDEA or another Java IDE

1. Clone the repository

git clone https://github.com/siddharthtrivedi-dev/Bank-Management-System.git

2. Open the project

Open the downloaded project in IntelliJ IDEA.

3. Configure dependencies

Add the following JAR files from the "lib/" directory to your project classpath:

- "mysql-connector-java-8.0.28.jar"
- "jcalendar-tz-1.3.3-4.jar"

4. Configure the database

Create the MySQL database and required tables before running the application.

«Note: The original SQL initialization file is not currently available. A verified database setup script is still to be added.»

5. Configure environment variables

The database connection uses environment variables instead of hardcoded credentials.

Variable| Description
"DB_URL"| MySQL JDBC connection URL
"DB_USER"| MySQL username
"DB_PASSWORD"| MySQL password

Example:

DB_URL=jdbc:mysql://localhost:3306/your_database
DB_USER=your_username
DB_PASSWORD=your_password

Set these variables in your development environment.

6. Run the application

Run "Login.java" after configuring the database and project dependencies.

📦 Dependencies

Library| Purpose
MySQL Connector/J 8.0.28| MySQL database connectivity
JCalendar 1.3.3-4| Date selection component

Both dependencies are included in the repository under "lib/".

🔮 Future Enhancements

- [ ] Add a complete database initialization script.
- [ ] Improve input validation and exception handling.
- [ ] Implement prepared statements throughout database operations.
- [ ] Improve transaction security and PIN handling.
- [ ] Add transaction receipts and account statements.
- [ ] Enhance the graphical user interface.
- [ ] Add application screenshots and documentation.

👨‍💻 Author

<div align="center">Siddharth Trivedi

Java Developer | MCA (AI/ML)

""GitHub" (https://img.shields.io/badge/GitHub-siddharthtrivedi--dev-181717?style=for-the-badge&logo=github)" (https://github.com/siddharthtrivedi-dev)

</div>---

<div align="center">If you find this project interesting, consider giving it a ⭐!

Built with ☕ Java and MySQL.

</div>
