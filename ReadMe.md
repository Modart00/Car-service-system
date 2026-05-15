# 🚗 Car Service Management System

A Java-based **Car Service Management System** developed with **Object-Oriented Programming (OOP)** principles and **MySQL database integration using JDBC**.

This application allows users to manage customers, vehicles, mechanics, and vehicle service records through a structured system architecture.

---

## 📌 Features

### 👤 Customer Management
- Add new customers
- View customer list
- Find customer by ID
- Update customer information
- Delete customers

### 🚘 Vehicle Management
- Add vehicles
- Assign vehicle owners
- View vehicle list
- Find vehicle by ID
- Update vehicle information
- Delete vehicles

### 🔧 Mechanic Management
- Add mechanics
- View mechanic list
- Find mechanic by ID
- Update mechanic information
- Delete mechanics

### 🛠️ Service Record Management
- Create service records
- Assign customer, vehicle, and mechanic
- Add problem description
- Set service date
- Track service status:
  - `PENDING`
  - `IN_PROGRESS`
  - `COMPLETED`
  - `CANCELLED`
- Update service records
- Delete service records

---

## 🧱 Technologies Used

- **Java**
- **JavaFX** *(UI)*
- **MySQL**
- **JDBC**
- **Object-Oriented Programming**
- **DAO Pattern**
- **Layered Architecture**
- **IntelliJ IDEA**

---

## 🗄️ Database Structure

The system uses relational database architecture with **Foreign Key relationships**.

### Tables

#### `customers`
Stores customer information.

| Column | Type |
|--------|------|
| id | INT |
| name | VARCHAR |
| phone | VARCHAR |
| email | VARCHAR |

---

#### `vehicles`
Stores vehicle information.

| Column | Type |
|--------|------|
| id | INT |
| plate | VARCHAR |
| brand | VARCHAR |
| model | VARCHAR |
| production_year | INT |
| customer_id | FK |

---

#### `mechanics`
Stores mechanic information.

| Column | Type |
|--------|------|
| id | INT |
| name | VARCHAR |
| specialization | VARCHAR |
| salary | DOUBLE |

---

#### `service_records`
Stores service history of vehicles.

| Column | Type |
|--------|------|
| id | INT |
| customer_id | FK |
| vehicle_id | FK |
| mechanic_id | FK |
| problem | TEXT |
| service_date | DATE |
| status | VARCHAR |
| price | DOUBLE |

---

## 🧩 OOP Concepts Used

- **Encapsulation**
- **Composition**
- **Enum**
- **Layered Architecture**
- **DAO Pattern**
- **Object Relationships**
- **ArrayList Collections**

---

## 📂 Project Structure

```text
src
│
├── app
├── menu
├── model
├── dao
├── service
└── util
```

---

## ⚙️ Setup

### 1. Clone the repository

```bash
git clone YOUR_REPOSITORY_LINK
```

### 2. Create MySQL database

```sql
CREATE DATABASE vehicle_service_db;
```

### 3. Run `database.sql`

Create all required tables.

### 4. Add MySQL Connector/J

Download and add MySQL Connector to project dependencies.

### 5. Run the application

Run:

```text
App.java
```

---

## 📸 Screenshots

> Add your JavaFX UI screenshots here.

---

## 👨‍💻 Developer

**Bekir Yıldız**  
Computer Engineering Student
