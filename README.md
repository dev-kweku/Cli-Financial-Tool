# CLI-FINANCIAL-TOOL

A simple Java-based banking and transaction analytics system that demonstrates object-oriented programming, transaction management, and financial reporting using `BigDecimal` for accurate monetary calculations.

---

## Features

* Create a bank account with:

    * Account ID
    * Account owner
    * Opening balance
* Deposit funds with transaction descriptions
* Withdraw funds with transaction descriptions
* Maintain transaction history (ledger)
* Analyze transactions:

    * Total deposits
    * Total expenses
    * Count transactions by type
    * Detect high-value transactions
* Financial dashboard summary
* Uses `BigDecimal` for precise financial calculations

---

## Technologies Used

* Java 17+ (Recommended)
* Java Collections Framework
* `BigDecimal` for monetary operations

---

## Project Structure

```text
project/
│
├── Main.java
├── BankAccount.java
├── Transaction.java
├── TransactionType.java
└── TransactionAnalytics.java
```

---

## Classes Overview

### `Main`

Application entry point.

Responsibilities:

* Creates a bank account
* Performs deposits and withdrawals
* Displays analytics and reports

---

### `BankAccount`

Handles account operations.

Key Methods:

```java
deposit(BigDecimal amount, String description)
withdraw(BigDecimal amount, String description)
getBalance()
getLedger()
```

---

### `Transaction`

Represents a financial transaction.

Example fields:

```java
amount
description
type
timestamp
```

---

### `TransactionType`

Enum representing transaction categories.

Example:

```java
DEPOSIT
WITHDRAWAL
```

---

### `TransactionAnalytics`

Provides financial analytics utilities.

Key Methods:

```java
totalCredits(List<Transaction> history)
totalDebits(List<Transaction> history)
countByType(List<Transaction> history)
largeTransactions(List<Transaction> history, BigDecimal threshold)
```

---

## Sample Output

```text
FINANCIAL DASHBOARD
Owner : FRIMPSOFT ADMIN | Account: ACC-FRIM-001
-----------------------------
Total Deposits: GHS    1850.75
Total Expenses: GHS     165.50
Final Balance: GHS    3685.25

Transaction Activity:
DEPOSIT: 2 occurrences
WITHDRAWAL: 2 occurrences

---HIGH VALUE ALERTS (Sorted High to Low) ---
ALERT: GHS 1500.00 - Project Milestone: Payment Gateway API
```

---

## How to Run

### 1. Compile the project

```bash
javac *.java
```

### 2. Run the application

```bash
java Main
```

---

## Example Transactions

### Deposits

* Project Milestone Payment
* Stock Dividend

### Withdrawals

* Server Hosting
* Domain Renewal

---

## Key Concepts Demonstrated

* Object-Oriented Programming (OOP)
* Encapsulation
* Enums
* Exception Handling
* Java Streams/Collections
* Financial computations with `BigDecimal`

---

## Error Handling

The application handles:

* Invalid account creation
* Invalid transaction amounts
* Insufficient balance
* General transaction exceptions

Example:

```java
catch(Exception e){
    System.out.println("Transaction Error :" + e.getMessage());
}
```

---

## Future Improvements

Possible enhancements:

* Database integration
* REST API support
* GUI dashboard
* User authentication
* Transaction timestamps
* Export reports to PDF/CSV
* Multi-account management

---

## Author

Developed for learning and demonstrating:

* Java Banking Systems
* Financial Analytics
* Clean OOP Design

---

## License

This project is open-source and free to use for educational purposes.
