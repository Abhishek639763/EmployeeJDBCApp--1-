# EmployeeJDBCApp

A tiny console app that performs CRUD (Create, Read, Update, Delete) on an **employees** table using **Java + JDBC**.
Choose either **MySQL** or **PostgreSQL** by setting your JDBC URL and credentials.

## Quickstart

1. **Install** JDK 17+ and Maven.
2. **Create DB & table** (pick one database):

### MySQL
```sql
CREATE DATABASE IF NOT EXISTS employees_db;
USE employees_db;
CREATE TABLE IF NOT EXISTS employees (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  role VARCHAR(50) NOT NULL,
  salary DECIMAL(10,2) NOT NULL
);
```

### PostgreSQL
```sql
CREATE DATABASE employees_db;
-- connect to employees_db then
CREATE TABLE IF NOT EXISTS employees (
  id SERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  role VARCHAR(50) NOT NULL,
  salary NUMERIC(10,2) NOT NULL
);
```

3. **Configure connection** in `src/main/resources/db.properties` (or via env vars `DB_URL`, `DB_USER`, `DB_PASSWORD`).  
   Examples:
   - MySQL: `jdbc:mysql://localhost:3306/employees_db?useSSL=false&serverTimezone=UTC`
   - PostgreSQL: `jdbc:postgresql://localhost:5432/employees_db`

4. **Build & run**
```bash
mvn -q clean package
java -jar target/EmployeeJDBCApp-1.0.0-jar-with-dependencies.jar
```

## Features
- Uses `PreparedStatement` everywhere to **prevent SQL Injection**
- Clean `EmployeeDAO` with CRUD methods
- Auto-creates table if absent on startup

## Sample session
```
=== Employee DB App ===
1) Add Employee
2) View All Employees
3) View Employee by ID
4) Update Employee
5) Delete Employee
0) Exit
Choose: 1
Name: Asha
Role: Developer
Salary: 75000
Inserted employee with ID: 1

Choose: 2
Employee{id=1, name='Asha', role='Developer', salary=75000.0}

Choose: 4
Enter ID to update: 1
New name (Asha):
New role (Developer): Senior Developer
New salary (75000.0): 90000
Updated successfully.

Choose: 3
Enter ID: 1
Employee{id=1, name='Asha', role='Senior Developer', salary=90000.0}

Choose: 5
Enter ID to delete: 1
Deleted successfully.
```

---

**Notes**  
- Default drivers included: MySQL `com.mysql:mysql-connector-j` and PostgreSQL `org.postgresql:postgresql` (runtime scope).
- Edit `pom.xml` versions as needed.
