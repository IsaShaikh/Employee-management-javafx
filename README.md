# 🧑‍💼 Employee Management System – JavaFX + MySQL

A fully functional **CRUD-based Employee Management Application** built with **JavaFX**, **MySQL**, and **JDBC**.  
This project allows users to manage employee records with advanced search and filtering features in a modern, responsive UI.

---

## 🚀 Features

### **Core CRUD Operations**
- **Create:** Add a new employee using the form fields and the **"Add Employee"** button.
- **Read:** View all employees from the database in a **TableView** on application start.
- **Update:** Select an employee, edit their details, and save with the **"Update"** button.
- **Delete:** Remove an employee with a confirmation dialog.

### **Advanced Filtering**
- **Live Text Search:** Filter employees in real-time by **name, email, or position**.
- **Salary Range Filter:** Search employees within a given **minimum & maximum salary**.
- **Combined Filtering:** Apply both filters together for precise queries  
  *(Example: Find all "Engineers" with salaries between 800,000 and 1,200,000)*.

### **User Experience**
- **Responsive UI:** Adapts to all window sizes with a **GridPane** layout.
- **Full-Screen Mode:** Toggle immersive mode with a single click.
- **Modern Styling:** Professional look with `styles.css` (custom fonts, colors, hover effects).
- **Form Validation:** Ensures all fields are filled with correct formats.
- **Unique Email Constraint:** Prevents duplicate employee emails.
- **No-Change Detection:** Warns if you try to update without making changes.

---

## 🛠️ Technologies Used
- **Java 21**
- **JavaFX** (FXML for layout, Java for logic)
- **MySQL** (Relational Database)
- **JDBC** (MySQL Connector/J)
- **Maven** (Build & Dependency Management)
- **CSS** (UI Styling)
- **MVC + DAO Pattern** (Clean, maintainable code structure)

---

## 📂 Project Structure
```aiignore
│── src/
│ ├── main/
│ │ ├── java/
│ │ │ └── com/isa/employeeapp/
│ │ │ ├── config/
│ │ │ │ └── DatabaseConnection.java
│ │ │ ├── controller/
│ │ │ │ └── DashboardController.java
│ │ │ ├── dao/
│ │ │ │ └── EmployeeDAO.java
│ │ │ ├── model/
│ │ │ │ └── Employee.java
│ │ │ └── Main.java
│ │ ├── resources/
│ │ │ └── com/isa/employeeapp/
│ │ │ ├── dashboard-view.fxml
│ │ │ └── styles.css
│── module-info.java
│── pom.xml
│── README.md
└── .gitignore
```

---

## 🗄 Database Setup
Run the following SQL commands before starting the application:

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS employee_db;

-- Select database
USE employee_db;

-- Create employees table
CREATE TABLE employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    position VARCHAR(100) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL
);
```
---

## ▶️ How to Run

1. Clone the repository
 ```aiignore
git clone https://github.com/your-username/employee-management.git
cd employee-management
```
2. ConConfigure Database Connection 
  - Update your MySQL username & password in:
```aiignore
src/main/java/com/isa/employeeapp/config/DatabaseConnection.java
```
3.Build & Run
- Using Maven:
```aiignore
mvn clean install
mvn javafx:run
```
- Or open in IntelliJ/Eclipse and run Main.java.

---
## 📸 Sample Video
Below is an example of JavaFx Crud Application (With All features Covered):



https://github.com/user-attachments/assets/62820b02-aeee-41ce-bd3b-072dddcb32d1



---
## 🔮 Future Enhancements

I am open to suggestions and plan to continue developing this Application with new Ideas :).

---

## 🤝 Contact

#### 🧑‍💻 Isa Shaikh - [isashaikh2005@gmail.com](mailto:isashaikh2005@gmail.com)

#### 🔗Project Link: [JavaFx-Responsive-Crud-App](https://github.com/IsaShaikh/TodoList-java-swing)](https://github.com/IsaShaikh/Employee-management-javafx)
