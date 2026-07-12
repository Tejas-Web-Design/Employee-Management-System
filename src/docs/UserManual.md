# Employee Management System - User Manual

## Introduction

The Employee Management System is a Java console-based application designed to simplify employee record management.

The application allows users to:

- Add employees
- View employee records
- Search employees
- Update employee information
- Delete employees
- Generate reports
- Save employee data
- Load employee data

---

# Starting the Application

Run

```
EmployeeManagementSystem.java
```

The following menu will appear.

```
========== EMPLOYEE MANAGEMENT SYSTEM ==========

1. Add Employee
2. View Employees
3. Search Employee
4. Update Employee
5. Delete Employee
6. Generate Reports
7. Save Employees
8. Load Employees
9. Exit
```

---

# Menu Options

## 1. Add Employee

Allows the user to register a new employee.

Required Information

- Employee ID
- Name
- Department
- Position
- Salary

Example

```
Employee ID : EMP101

Name : John Smith

Department : IT

Position : Software Engineer

Salary : 65000
```

After successful validation

```
Employee Added Successfully.
```

---

## 2. View Employees

Displays all employee records in a formatted table.

Information displayed includes

- Employee ID
- Name
- Department
- Position
- Salary
- Joining Date

---

## 3. Search Employee

Search employees using one of three methods.

### Search by ID

Displays a single employee record.

### Search by Name

Displays all matching employees.

### Search by Department

Displays all employees belonging to a department.

---

## 4. Update Employee

Allows modification of employee information.

Update

- Name
- Department
- Position
- Salary

Employee ID remains unchanged.

---

## 5. Delete Employee

Deletes an employee record permanently.

The application asks for the Employee ID.

After deletion

```
Employee Deleted Successfully.
```

---

## 6. Generate Reports

Displays employee reports.

Available reports include

### Complete Employee Report

Displays all employee information.

### Salary Statistics

Shows

- Total Employees
- Total Salary
- Average Salary
- Highest Salary
- Lowest Salary

### Department Summary

Displays employee count department-wise.

### Position Summary

Displays employee count position-wise.

---

## 7. Save Employees

Stores all employee records into the data file.

File

```
employees.dat
```

---

## 8. Load Employees

Loads previously saved employee records.

The application restores all employee information.

---

## 9. Exit

Terminates the application safely.

---

# Input Validation

The application validates all important inputs.

Examples

✔ Salary cannot be negative.

✔ Employee ID should be unique.

✔ Invalid menu choices are rejected.

✔ Empty fields are not accepted.

---

# Exception Handling

The application handles common runtime errors.

Examples

- Invalid numeric input
- File not found
- File read/write errors
- Invalid employee search
- Duplicate Employee IDs

Error messages are displayed without terminating the application.

---

# Data Storage

Employee records are stored using Java Serialization.

Data File

```
employees.dat
```

The application automatically loads existing records during startup if the file is available.

---

# Best Practices

- Save employee data before exiting.
- Use unique Employee IDs.
- Enter valid salary values.
- Keep the employees.dat file safe.
- Do not manually edit the data file.

---

# Sample Workflow

```
Start Application

↓

Add Employee

↓

View Employees

↓

Search Employee

↓

Update Employee

↓

Generate Reports

↓

Save Employees

↓

Exit
```

---

# Keyboard Navigation

The application is completely menu-driven.

Users only need to enter the corresponding menu number to perform operations.

Example

```
Enter Choice : 1
```

---

# Closing the Application

Select

```
9. Exit
```

The program terminates successfully.

---

# Support

If unexpected errors occur

- Verify Java installation.
- Ensure all source files are present.
- Confirm that the project compiles successfully.
- Check that the data directory is accessible.

---

Thank you for using the Employee Management System.