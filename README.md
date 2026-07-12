# 👨‍💼 Employee Management System

> A Java Console-Based Employee Management System developed using Object-Oriented Programming principles, Java Collections Framework, File Handling, and Exception Handling.

![Java](https://img.shields.io/badge/Java-17-orange?logo=java)
![OOP](https://img.shields.io/badge/OOP-Concepts-blue)
![Collections](https://img.shields.io/badge/Collections-ArrayList%20%26%20HashMap-green)
![File Handling](https://img.shields.io/badge/File%20Handling-Serialization-red)
![Status](https://img.shields.io/badge/Project-Completed-brightgreen)

---

# 📖 Overview

The **Employee Management System** is a console-based Java application that helps organizations efficiently manage employee records. The application supports complete CRUD operations, employee search, report generation, persistent file storage, and robust exception handling.

The project was developed as part of the **Java Internship at Developers Arena** to strengthen practical Java programming skills and demonstrate the application of Object-Oriented Programming concepts.

---

# ✨ Features

- ✅ Add Employee
- ✅ View All Employees
- ✅ Update Employee
- ✅ Delete Employee
- ✅ Search by Employee ID
- ✅ Search by Name
- ✅ Search by Department
- ✅ Salary Statistics Report
- ✅ Department-wise Report
- ✅ Position-wise Report
- ✅ Employee Count Report
- ✅ File Save & Load (Serialization)
- ✅ Input Validation
- ✅ Exception Handling
- ✅ Menu-Driven Console Interface

---

# 🛠 Technologies Used

| Technology | Purpose |
|------------|----------|
| Java | Programming Language |
| Eclipse IDE | Development Environment |
| Java Collections | Data Storage |
| ArrayList | Dynamic Employee Storage |
| HashMap | Fast Employee Lookup |
| File Handling | Data Persistence |
| Serialization | Save & Load Employee Objects |
| Exception Handling | Error Management |

---

# 📂 Project Structure

```
Employee-Management-System
│
├── src
│   ├── Employee.java
│   ├── EmployeeManager.java
│   ├── EmployeeManagementSystem.java
│   ├── EmployeeFileHandler.java
│   ├── EmployeeReportGenerator.java
│   └── ValidationUtils.java
│
├── data
│   └── employees.dat
│
├── docs
│   ├── Project Documentation.pdf
│   ├── InstallationGuide.md
│   ├── UserManual.md
│   └── SampleEmployeeData.md
│
├── screenshots
│
├── README.md
│
└── LICENSE
```

---

# 🏗 System Architecture

```
               User
                 │
                 ▼
      EmployeeManagementSystem
                 │
                 ▼
          EmployeeManager
      ┌──────────┼───────────┐
      ▼          ▼           ▼
Validation   Reports   File Handler
      │                      │
      ▼                      ▼
 ArrayList<Employee>    employees.dat
      │
      ▼
 HashMap<String, Employee>
```

---

# 🔄 Application Workflow

```
Start Application
        │
        ▼
 Display Main Menu
        │
        ▼
 Select Operation
        │
        ▼
Perform CRUD / Search / Reports
        │
        ▼
Validate Data
        │
        ▼
Save or Load Employee Records
        │
        ▼
 Display Result
        │
        ▼
Exit
```

---

# 📊 Data Structures Used

## ArrayList

Used for:

- Employee Storage
- Display Records
- Report Generation
- Iteration

---

## HashMap

Used for:

- Fast Employee Lookup
- Duplicate Employee ID Checking

---

# 📁 File Storage

Employee information is stored using Java Object Serialization.

```
employees.dat
```

This enables automatic loading of employee data when the application starts.

---

# 💻 Main Menu

```
==============================
EMPLOYEE MANAGEMENT SYSTEM
==============================

1. Add Employee
2. View Employees
3. Search Employee
4. Update Employee
5. Delete Employee
6. Generate Reports
7. Save Employee Data
8. Load Employee Data
9. Exit
```

---

# 📈 Reports Generated

- Salary Statistics
- Department Summary
- Position Summary
- Employee Count
- Average Salary
- Highest Salary
- Lowest Salary

---

# 🧪 Testing

The project has been tested using:

- Functional Testing
- Unit Testing
- Integration Testing
- Validation Testing
- Boundary Testing
- Exception Testing
- File Handling Testing
- Performance Testing

✔ All test cases passed successfully.

---

# 📷 Screenshots

MainMenu.png
<img width="587" height="250" alt="Screenshot 2026-07-11 224157" src="https://github.com/user-attachments/assets/186c4297-8772-482d-ad63-a8d0a7bd2467" />


AddEmployee.png
<img width="663" height="497" alt="Screenshot 2026-07-11 224421" src="https://github.com/user-attachments/assets/37136552-512e-425c-99ef-b56a33f5712f" />


SearchEmployee.png
<img width="1012" height="582" alt="Screenshot 2026-07-11 224956" src="https://github.com/user-attachments/assets/5c2fd084-2301-41d7-9fb7-0fdb811f8d7a" />


UpdateEmployee.png
<img width="617" height="468" alt="Screenshot 2026-07-11 225249" src="https://github.com/user-attachments/assets/f2c9fe3d-5e10-4de3-899b-d42d55d00f43" />


DeleteEmployee.png
<img width="568" height="401" alt="Screenshot 2026-07-11 225340" src="https://github.com/user-attachments/assets/f6eef321-42b5-4406-8061-31f5c0432d5d" />


Reports.png
<img width="683" height="652" alt="Screenshot 2026-07-11 225454" src="https://github.com/user-attachments/assets/2e83bbd9-68f4-49aa-97df-bb7094337653" />


SaveFile.png
<img width="507" height="312" alt="Screenshot 2026-07-11 225632" src="https://github.com/user-attachments/assets/6a5e3b2f-d0f2-46f6-a616-b91bbbae8b26" />


LoadFile.png
<img width="528" height="313" alt="Screenshot 2026-07-11 225706" src="https://github.com/user-attachments/assets/2dcd4cd7-2a36-4f71-bdcc-3527f88f8f3e" />


---

# 🚀 Installation

Clone the repository

```bash
git clone https://github.com/Tejas-Web-Design/Employee-Management-System
```

Open Eclipse

Import Existing Java Project

Run

```
EmployeeManagementSystem.java
```

---

# 📚 Learning Outcomes

This project improved my understanding of:

- Object-Oriented Programming
- Java Collections Framework
- File Handling
- Serialization
- Exception Handling
- Modular Programming
- Report Generation
- Software Documentation
- Testing & Validation

---

# 🎯 Future Enhancements

- Java Swing GUI
- JavaFX Interface
- MySQL Database
- Login Authentication
- Attendance Management
- Payroll Module
- Leave Management
- Spring Boot REST API
- Web Version
- Cloud Storage

---

# 👨‍💻 Author

**Tejasri Konidena**

Java Developer

Developers Arena Java Internship

2026

---

# 📄 License

This project is developed for educational purposes as part of the **Developers Arena Java Internship**.

---

# ⭐ If you like this project

Give it a ⭐ on GitHub.
