# Bank Management System

A desktop-based Bank Management System developed using Java Swing, Java AWT, and MySQL. It supports basic banking operations such as account creation, deposits, withdrawals, and balance enquiries.

## Features

- User Registration
- Login System
- Deposit and Withdrawal
- Fast Cash
- PIN Management
- Balance Enquiry

## Technologies Used

- Java
- Java Swing
- Java AWT
- MySQL
- JDBC
- JCalendar

## Project Structure

```text
Bank-Management-System/
│
├── lib/
│   ├── jcalendar-tz-1.3.3-4.jar
│   └── mysql-connector-java-8.0.28.jar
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
│   │           ├── Pin.java
│   │           ├── Signup.java
│   │           ├── Signup2.java
│   │           ├── Signup3.java
│   │           ├── Withdrawl.java
│   │           ├── main_Class.java
│   │           └── mini.java
│   │
│   └── icon/
│       ├── atm2.png
│       ├── backbgg.png
│       ├── bankback.png
│       ├── banklogo1.png
│       ├── card.png
│       └── provider.png
│
├── .gitignore
├── database.sql
└── README.md
```

## Requirements

- Java JDK
- MySQL Server
- IntelliJ IDEA or any Java IDE

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/siddharthtrivedi-dev/Bank-Management-System.git
   ```

2. Open the project in your IDE.
3. Add the JAR files from the `lib` folder to the project classpath.
4. Open MySQL Workbench.
5. Import and execute the `database.sql` file.
6. Configure the database connection in `Conn.java` or set the required environment variables.
7. Run `Login.java` to launch the application.

## Database

The project uses MySQL for storing customer information, account details, login credentials, and transaction records.

The database schema and table creation queries are provided in `database.sql`.

## Author

**Siddharth Trivedi**

GitHub: [@siddharthtrivedi-dev](https://github.com/siddharthtrivedi-dev)
