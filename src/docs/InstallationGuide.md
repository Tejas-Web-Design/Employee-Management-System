# Employee Management System - Installation Guide

## Overview

This guide provides step-by-step instructions for installing, compiling, and running the Employee Management System developed in Java.

---

# Prerequisites

Before running the project, ensure the following software is installed on your computer.

- Java Development Kit (JDK) 8 or later
- Eclipse IDE (Recommended) or any Java IDE
- Command Prompt / Terminal
- Git (Optional)

---

# Project Structure

```
EmployeeManagementSystem/
│
├── src/
│   ├── Employee.java
│   ├── EmployeeManager.java
│   ├── EmployeeFileHandler.java
│   ├── EmployeeReportGenerator.java
│   ├── ValidationUtils.java
│   └── EmployeeManagementSystem.java
│
├── data/
│   └── employees.dat
│
├── docs/
│
├── reports/
│
└── README.md
```

---

# Installation Steps

## Step 1: Install Java

Download and install the latest JDK.

After installation, verify Java is installed correctly.

```
java -version
```

Example Output

```
java version "22"
```

---

## Step 2: Download the Project

Clone the repository

```
git clone https://github.com/yourusername/EmployeeManagementSystem.git
```

Or download the ZIP file and extract it.

---

## Step 3: Open the Project

Open Eclipse IDE.

Select

```
File
→ Open Projects from File System
```

or

```
File
→ Import
→ Existing Projects into Workspace
```

Choose the project folder.

---

## Step 4: Build the Project

If using Eclipse

```
Project
→ Build Automatically
```

Ensure there are no compilation errors.

---

## Step 5: Run the Project

Right-click

```
EmployeeManagementSystem.java
```

Select

```
Run As
→ Java Application
```

---

# Command Line Compilation

Navigate to the src folder.

Compile

```
javac *.java
```

Run

```
java EmployeeManagementSystem
```

---

# Data Storage

Employee records are automatically stored using Java Serialization.

File location

```
data/employees.dat
```

If the file does not exist, it will be created automatically after saving employee records.

---

# Troubleshooting

## Java Not Installed

Check

```
java -version
```

If Java is not recognized, install JDK and configure the PATH environment variable.

---

## Compilation Errors

Ensure

- All Java files are inside the src folder.
- JDK version is 8 or higher.
- No files are missing.

---

## Launch Error

If Eclipse displays

```
Selection does not contain a main type
```

Clean the project.

```
Project
→ Clean
```

Then rebuild and run again.

---

## Data File Not Found

This is normal during the first execution.

The application automatically creates the data file after saving employee records.

---

# System Requirements

| Component | Requirement |
|-----------|-------------|
| Operating System | Windows/Linux/macOS |
| JDK | Version 8+ |
| RAM | 2 GB Minimum |
| Storage | 100 MB |
| IDE | Eclipse (Recommended) |

---

# Installation Complete

The Employee Management System is now ready for use.

Run the application and begin managing employee records.