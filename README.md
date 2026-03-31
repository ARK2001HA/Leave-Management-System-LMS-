# 🏢 Leave Management System (LMS)

## 📌 Project Overview

This is a backend application built using Spring Boot to manage employee leave applications and approvals.

It supports:

* Employee leave application
* Leave balance validation
* Overlap & backdate restriction
* Manager approval workflow (extendable)

---

## ⚙️ Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* SQL SERVER MANAGEMENT STUDIO
* Lombok
* Swagger (Optional)

---

## 🚀 Setup Instructions

### 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/leave-management-system.git
cd leave-management-system
```

### 2️⃣ Configure Database

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/lms_db
spring.datasource.username=root
spring.datasource.password=yourpassword
```

### 3️⃣ Create Database

```sql
CREATE DATABASE lms_db;
```

### 4️⃣ Run Application

Run `LmsApplication.java`

---

## 👤 Sample Data

```sql
INSERT INTO user (name, email, role, sick_balance, casual_balance, earned_balance)
VALUES ('Anand', 'anand@test.com', 'EMPLOYEE', 12, 12, 20);
```

---

## 📡 API Endpoints

### 🔹 Apply Leave

**POST** `/api/leave/apply`

```json
{
  "userId": 1,
  "leaveType": "SICK",
  "startDate": "2026-04-02",
  "endDate": "2026-04-04",
  "reason": "Fever"
}
```

---

### 🔹 Test API

**GET** `/api/leave/test`

---

## ✅ Features Implemented

* Leave application
* Leave balance validation
* Prevent overlapping leaves
* Prevent backdated requests
* Default leave status = PENDING

---

## ⚠️ Assumptions

* Each user has fixed yearly leave balance:

  * Sick: 12
  * Casual: 12
  * Earned: 20
* No authentication implemented (can be extended)
* Manager approval flow can be added as future enhancement

---

## 🔥 Future Enhancements

* Manager approval/rejection API
* JWT Authentication
* Email notifications
* Role-based access control
* AWS deployment

---

## 📌 Notes

* Tested using Postman
* Data validated at service layer
* Clean architecture followed (Controller → Service → Repository)

---

## 👨‍💻 Author

Anand Raj Keshari
