# College Management System

### A Menu-Driven Student, Staff, Fee and Academic Management Application Using Java

## 📌 Project Overview

The College Management System is a console-based application developed using Java to simplify and manage various college administrative activities.

The system provides separate login interfaces for Admin, Staff and Students. It allows the administrator to manage student records, maintain fee details, process fee transactions and manage staff information. Staff members can access student information and manage academic marks, while students can log in to view their personal profiles.

The application uses **Linked Lists and File Handling** to manage records and maintain data permanently, even after the application is closed.

## ✨ Key Features

### 1. Admin Module

The Admin module provides access to the main college management operations.

- Add new student records.
- Search students using their roll numbers.
- Modify existing student information.
- Display all registered students.
- Delete student records.
- Manage student fee cards.
- Search student fee details.
- Add and manage fee transactions.
- Add new staff members.
- Display staff details.

### 2. Staff Module

The Staff module allows authorized staff members to perform academic-related operations.

- Staff login authentication.
- Search student records.
- Display student information.
- Add or update student marks.
- View student marks.
- Validate marks against maximum marks.

### 3. Student Module

Students can log in using their roll number and password.

- Student login authentication.
- View personal profile details.
- Access registered student information.

### 4. Fee Management System

The application maintains individual student fee records.

- Maintain tuition fees.
- Maintain hostel fees.
- Maintain transport fees.
- Maintain library fees.
- Calculate total fees.
- Track paid amounts.
- Calculate remaining fee balances.
- Display fee details for individual students.

### 5. Transaction Management

The system maintains student fee payment records.

- Accept student fee payments.
- Validate payment amounts.
- Generate transaction numbers.
- Display payment receipts.
- Record transaction dates.
- Maintain transaction history.
- Track remaining balances.

### 6. Data Persistence

The application uses text files to store information permanently.

| File Name | Purpose |
|---|---|
| `student.txt` | Stores student records |
| `studentfee.txt` | Stores student fee details |
| `transactions.txt` | Stores payment transaction history |
| `staff.txt` | Stores staff information |
| `marks.txt` | Stores student marks |

Existing records are loaded when the application starts, and updates are saved to the respective files.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Data Structures:** Singly Linked Lists
- **Data Storage:** Text File Handling
- **Input Handling:** Scanner
- **Java Libraries:** `java.util`, `java.io`, `java.time`

## 🧠 Java Concepts Implemented

| Java Concept | Implementation |
|---|---|
| Classes and Objects | Student, Fee, Staff and Marks records |
| Linked Lists | Dynamic management of student, fee, staff and marks records |
| Structures and Node Linking | Maintaining records through nodes and next references |
| File Handling | Reading and writing records using text files |
| BufferedReader | Reading stored records |
| BufferedWriter | Saving records |
| Scanner | Accepting user input |
| Methods | Dividing operations into reusable functions |
| Conditional Statements | Validating login and user operations |
| Switch Statements | Implementing menu-driven navigation |
| Loops | Traversing linked lists and processing menus |
| Exception Handling | Handling file-related exceptions |
| Date and Time API | Recording transaction dates |

## 📂 Project Structure

```text
CollegeManagementSystem/
│
├── CollegeManagementSystem_Updated.java
│
├── student.txt
├── studentfee.txt
├── transactions.txt
├── staff.txt
├── marks.txt
│
├── .gitignore
└── README.md
```

## ▶️ How to Run the Project

### Prerequisites

- Java Development Kit (JDK) installed.
- Command Prompt or any Java-supported IDE.

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Navigate to the Project Folder

```bash
cd CollegeManagementSystem
```

### Step 3: Compile the Java Program

```bash
javac CollegeManagementSystem_Updated.java
```

### Step 4: Run the Application

The main method is inside the `LL` class.

```bash
java LL
```

### Step 5: Select User Login

The application displays the following main menu:

```text
===== COLLEGE MANAGEMENT SYSTEM =====

===== USER LOGIN =====

1. Admin
2. Staff
3. Student
4. Exit
```

Select the required login option and proceed with the available operations.

## 🎯 Learning Outcomes

Developing this project helped us gain practical experience in:

- Implementing linked lists for dynamic record management.
- Understanding object-oriented programming concepts.
- Performing file operations for permanent data storage.
- Developing role-based menu-driven applications.
- Managing student fee records and payment transactions.
- Implementing login authentication.
- Working with Java's Date and Time API.
- Organizing a large application into separate methods and record classes.

## 📌 Project Information

**Project Name:** College Management System

**Project Type:** Console-Based Application

**Programming Language:** Java

**Domain:** College Administration and Student Management

**Data Structure:** Singly Linked List

**Storage:** File-Based Data Persistence

**Repository:** [View Project on GitHub](YOUR_GITHUB_REPOSITORY_URL)

---

*Developed as an academic project to demonstrate practical Java programming, data structures, file handling and application development skills.*
