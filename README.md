Bank Management System

A desktop-based banking application developed using Java Swing and MySQL.

Overview

Bank Management System is a Java-based desktop application that provides a graphical interface for performing basic banking operations. It uses MySQL for database management and JDBC for database connectivity.

Features

- Customer registration and account creation
- Login authentication
- Deposit and withdrawal operations
- Fast cash withdrawal
- Balance enquiry
- Mini statement
- PIN management
- MySQL database connectivity

Technologies Used

Technology| Purpose
Java| Application development
Java Swing| Graphical user interface
MySQL| Database management
JDBC| Database connectivity
JCalendar| Date selection
IntelliJ IDEA| Development environment

Project Structure

Bank-Management-System/
│
├── lib/
│   ├── mysql-connector-java-8.0.28.jar
│   └── jcalendar-tz-1.3.3-4.jar
│
├── src/
│   ├── bank/
│   │   └── management/
│   │       └── system/
│   │           ├── BalanceEnquiry.java
│   │           ├── Conn.java
│   │           ├── Deposit.java
│   │           ├── FastCash.java
│   │           ├── Login.java
│   │           ├── main_Class.java
│   │           ├── mini.java
│   │           ├── Pin.java
│   │           ├── Signup.java
│   │           ├── Signup2.java
│   │           ├── Signup3.java
│   │           └── Withdrawl.java
│   │
│   └── icon/
│       └── Application image assets
│
├── .gitignore
└── README.md

Requirements

- Java JDK
- MySQL Server
- IntelliJ IDEA or another Java IDE

Installation

1. Clone the repository

git clone https://github.com/siddharthtrivedi-dev/Bank-Management-System.git

2. Open the project

Import the project into IntelliJ IDEA.

3. Configure dependencies

Add the JAR files from the "lib" directory to the project classpath.

4. Configure MySQL

Create the required database and tables in MySQL.

Note: The original SQL initialization file is not currently available in the repository.

5. Configure database credentials

Set the following environment variables:

DB_URL=jdbc:mysql://localhost:3306/your_database
DB_USER=your_username
DB_PASSWORD=your_password

6. Run the application

Run "Login.java" to launch the application.

Future Improvements

- Add a database initialization SQL script.
- Improve input validation and exception handling.
- Enhance transaction security.
- Improve the graphical user interface.
- Add transaction receipts and detailed account statements.

License

This project is available for educational and learning purposes.
