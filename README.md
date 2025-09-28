# Student Management System (Java + MySQL)

Μικρή εφαρμογή κονσόλας για διαχείριση φοιτητών.
Υλοποιεί CRUD (Create, Read, Update, Delete) λειτουργίες με βάση MySQL.

## Τεχνολογίες
- Java 17
- MySQL 8
- JDBC (MySQL Connector/J)

## Λειτουργίες
- Προσθήκη φοιτητή
- Προβολή όλων των φοιτητών
- Ενημέρωση στοιχείων
- Διαγραφή φοιτητή

## Database Setup
```sql
CREATE DATABASE student_db;
USE student_db;
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50),
    age INT,
    department VARCHAR(50),
    gpa DOUBLE
);
