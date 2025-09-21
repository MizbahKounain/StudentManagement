# Student Management System (Java + MySQL)

This is a simple **Student Management System** built with **Java (JDBC + MySQL)**.  
It demonstrates CRUD (Create, Read, Update, Delete) operations on a student database.

---

## 📌 Features
- Add a new student
- View all students
- Update existing student details
- Delete a student
- Search student by ID (in DAO layer)

---

## 🛠 Tech Stack
- Java 17+  
- MySQL 8+  
- JDBC (java.sql package)

---

## ⚙️ Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/MizbahKounain/StudentManagement.git
cd StudentManagement

### 2. Database Setup

Login to MySQL and create the database & table:
CREATE DATABASE studentdb;
USE studentdb;

CREATE TABLE students (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  age INT,
  email VARCHAR(100),
  course VARCHAR(100)
);

### 3. Configure Database Connection

In the project root, create a file named config.properties
db.url=jdbc:mysql://localhost:3306/studentdb?useSSL=false&serverTimezone=UTC
db.user=YOUR_MYSQL_USERNAME
db.password=YOUR_MYSQL_PASSWORD

▶️ Running the Project
```Using Terminal

Compile the Java files:
javac -d bin src/Student/*.java module-info.java

Run the program:
java -cp bin Student.Main

📂 Project Structure
src/Student/
│── Student.java        # Student entity (POJO)
│── StudentDAO.java     # DAO class for CRUD operations
│── DBConnection.java   # Manages DB connection (loads config from properties)
│── Main.java           # CLI interface
module-info.java
README.md
.gitignore
config.example.properties
config.properties   # (local only, ignored by Git)

🔒 Security Note
config.properties (with real DB credentials) is ignored by Git via .gitignore.
Only config.example.properties is included for reference.

🤝 Contribution
Fork the repo and open a PR with improvements.