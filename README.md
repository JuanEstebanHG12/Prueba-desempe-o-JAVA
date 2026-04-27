# HotelNova - Property Management System 🏨

## 📝 General Description
HotelNova is an internal Java SE application developed for a lodging chain to modernize the management of rooms, guests, users, and reservations. The system replaces manual spreadsheets and physical records to solve operational issues such as duplicate bookings, inconsistent room availability, and lack of information control.

The application is built using a layered architecture (Controller, Service, DAO, Model) and features a graphical interface via JOptionPane

---

## 🛠️ Key Features
* Room Management: Create, edit, and filter rooms by type, status (AVAILABLE/OCCUPIED), or price.
* Authentication & Security: Secure login system with role-based access control (ADMIN/RECEPTIONIST) and password hashing.
* Transactional Bookings: JDBC transactions ensure consistency during Check-in and Check-out processes.

---

## ⚙️ Prerequisites & Configuration

### 1. Database Setup
The system requires a PostgreSQL
* Create a database named hotelnovaDB.
* Run the necessary SQL scripts to generate tables for Rooms, Users, Guests, and Reservations.
* Requirement: You must manually register at least one Admin user in the database to gain initial access to the system.

### 2. Configuration File (config.properties)
Before running the application, you must create a config.properties file in the root directory with the following parameters:

# Database Connection
db.url=jdbc:postgresql://localhost:5432/hotelnovaDB
db.user=your_username
db.password=your_password
db.driver=org.postgresql.Driver

# Business Rules
horaCheckIn=15
horaCheckOut=12
iva=0.19

---

## 🚀 Execution Instructions

1. Clone the repository:
   git clone https://github.com/JuanEstebanHG12/Prueba-desempe-o-JAVA.git

2. Install dependencies: Ensure you have Maven and Java 17+ installed.
   mvn clean install

3. Launch: Execute the main class to open the JOptionPane menus.

---

## 🏗️ Technical Architecture
The project strictly follows these development standards:
* Persistence: JDBC using try-with-resources for efficient resource management
* Logging: Activity and errors are recorded in app.log using java.util.logging

---

## 👤 Coder Information
* Name: Juan Esteban Holguin
* Clan: HAMILTON
* Email: juanestebanhg12@gmail.com

