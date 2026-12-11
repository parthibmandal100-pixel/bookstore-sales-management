# Bookstore Sales Management System

**Student:** Sagnik Baral  
**University Roll Number:** 12130824027  
**Project type:** Java OOP Lab Mini-Project (starter implementation)

A small desktop application to maintain a bookstore's book inventory, record sales, automatically reduce stock, and view sales history.

## 1. Technology

- Java 17
- Java Swing (desktop user interface)
- JDBC
- MySQL 8+
- Maven

## 2. Features

1. Add a book to inventory.
2. View all books.
3. Search by ISBN, title, author, or category.
4. Update book details and stock.
5. Delete a book.
6. Record a sale using ISBN and quantity.
7. Validate available stock before completing a sale.
8. Reduce inventory and record the sale in one database transaction.
9. View sales history.

## 3. Project structure

```text
Bookstore-Sales-Management-System/
├── database/
│   └── bookstore_db.sql
├── src/
│   └── main/
│       ├── java/com/bookstore/
│       │   ├── Main.java
│       │   ├── config/DatabaseConnection.java
│       │   ├── dao/BookDAO.java
│       │   ├── dao/MySQLBookDAO.java
│       │   ├── dao/SaleDAO.java
│       │   ├── dao/MySQLSaleDAO.java
│       │   ├── model/PersonRecord.java
│       │   ├── model/Book.java
│       │   ├── model/Sale.java
│       │   ├── service/BookService.java
│       │   ├── service/SaleService.java
│       │   └── ui/
│       │       ├── BookstoreFrame.java
│       │       ├── BookPanel.java
│       │       ├── SalesPanel.java
│       │       └── SalesHistoryPanel.java
│       └── resources/db.properties.example
├── pom.xml
└── README.md
```

## 4. Database setup

1. Install and start MySQL Server.
2. Open MySQL Workbench or the MySQL command line.
3. Run `database/bookstore_db.sql`.
4. Copy `src/main/resources/db.properties.example` to `src/main/resources/db.properties`.
5. Set your MySQL username and password in `db.properties`.
6. Do not commit `db.properties` or real passwords to GitHub.

Alternatively, set environment variables before running:
- `BOOKSTORE_DB_URL`
- `BOOKSTORE_DB_USER`
- `BOOKSTORE_DB_PASSWORD`

## 5. Run the application

Install JDK 17+ and Maven, then open a terminal in the project folder:

```bash
mvn clean package
mvn exec:java -Dexec.mainClass="com.bookstore.Main"
```

If the Maven exec plugin is not configured on your machine, run the compiled class with the Maven dependency classpath, or add the Maven exec plugin to `pom.xml`. The runnable jar manifest is configured; package dependencies are not shaded into the jar.

## 6. OOP concepts demonstrated

- **Class and object:** `Book`, `Sale`, DAO, service and Swing classes.
- **Encapsulation:** private fields with public getters/setters.
- **Inheritance:** `Book` extends abstract class `PersonRecord`.
- **Abstraction:** abstract `PersonRecord` and DAO interfaces.
- **Polymorphism:** `BookDAO` and `SaleDAO` references use MySQL implementation objects.
- **Method overriding:** `Book.getRecordType()` and Swing table model `isCellEditable()`.
- **Constructors:** overloaded constructors in `Book`.
- **Exception handling:** validation and SQL exception handling in UI/service/DAO.
- **Packages and access modifiers:** separated packages and controlled visibility.
- **Collections:** `List<Book>` and `List<Sale>`.
- **JDBC:** prepared statements, result sets and transaction handling.
- **GUI:** Swing tabs, forms, buttons and tables.

## 7. Important notes

This is a functional starter prototype, not a guarantee of final academic compliance. Run it on the target computer, test every function, add screenshots, and prepare diagrams/report/test evidence based on the actual version you demonstrate. The assignment requires individual work and an explanation of the code in the viva. Sagnik should understand the implementation and make meaningful changes rather than submit it unchanged.

The assignment also requires separate SRS, UML diagrams, database design document, at least 10 executed test cases, final report and a presentation of at least 15 slides. Those are not represented as completed deliverables in this source-code ZIP.
