# AutoSync – Vehicle Inventory & Management System

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Backend-6DB33F)
![React](https://img.shields.io/badge/React-Frontend-61DAFB)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1)
![Tailwind CSS](https://img.shields.io/badge/Tailwind%20CSS-Styling-06B6D4)

## Overview

AutoSync is a full-stack vehicle inventory management application that enables owners to manage vehicle records, monitor inventory statistics, and track insurance and Pollution Under Control (PUC) certificate expiry dates through a centralized dashboard.

Developed as a college Java project, AutoSync extends traditional CRUD functionality with real-time-on-refresh inventory calculations and date-based expiry reminders.

## Features

- **Vehicle management:** Add, view, update and delete vehicle records.
- **Dashboard analytics:** View total vehicles owned, inventory value, available vehicles and sold vehicles.
- **Status distribution:** Visualize available, reserved, sold and under-maintenance vehicles.
- **Automatic expiry reminders:** Identify expired or soon-to-expire insurance and PUC certificates within a 15-day window.
- **Search and filtering:** Search by brand, model or registration number and filter by brand and status.
- **Data validation:** Prevent duplicate registration numbers and validate vehicle details.
- **Responsive interface:** React dashboard, reusable components, add/edit forms and delete confirmation dialogs.
- **Centralized exception handling:** Return meaningful API error responses.

Sold vehicles are excluded from current inventory value, ownership counts and expiry reminders. Reminders are calculated when the dashboard API is requested; no background scheduler or email notification service is required.

## Technology Stack

| Layer | Technologies |
| --- | --- |
| Backend | Java 21, Spring Boot, Spring Web MVC |
| Database | MySQL, MySQL Workbench |
| ORM | Spring Data JPA, Hibernate |
| Frontend | React, Vite, Tailwind CSS |
| API integration | Axios, REST, JSON |
| Navigation and icons | React Router, Lucide React |
| Build tools | Maven, npm |
| Development tools | IntelliJ IDEA, VS Code, Postman |

## System Architecture

```mermaid
flowchart TD
    A[React Frontend] -->|Axios / HTTP / JSON| B[REST Controllers]
    B --> C[Service Layer]
    C --> D[Spring Data JPA Repository]
    D --> E[(MySQL Database)]
```

The backend follows a layered architecture, separating HTTP request handling, business logic and database access.

## Database Schema

Database: `autosync`  
Table: `vehicles`

| Column | Data type | Constraint |
| --- | --- | --- |
| vehicle_id | BIGINT | Primary key, auto increment |
| brand | VARCHAR(50) | NOT NULL |
| year | INT | NOT NULL |
| model | VARCHAR(100) | NOT NULL |
| registration_no | VARCHAR(20) | NOT NULL, UNIQUE |
| price | DECIMAL(12,2) | NOT NULL |
| status | ENUM | NOT NULL |
| insurance_expiry | DATE | NOT NULL |
| puc_expiry | DATE | NOT NULL |

Vehicle statuses: `AVAILABLE`, `RESERVED`, `SOLD`, `UNDER_MAINTENANCE`.

## REST API Endpoints

Base URL: `http://localhost:8080/api`

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/vehicles` | Add a vehicle |
| GET | `/vehicles` | Retrieve all vehicles |
| GET | `/vehicles/{id}` | Retrieve a vehicle by ID |
| PUT | `/vehicles/{id}` | Update a vehicle |
| DELETE | `/vehicles/{id}` | Delete a vehicle |
| GET | `/dashboard/stats` | Retrieve inventory statistics |
| GET | `/dashboard/reminders` | Retrieve expiry reminders |

### Example vehicle request

`POST /api/vehicles`

```json
{
  "brand": "Hyundai",
  "model": "Verna",
  "year": 2022,
  "registrationNo": "GJ06AB1234",
  "price": 950000,
  "status": "AVAILABLE",
  "insuranceExpiry": "2027-01-15",
  "pucExpiry": "2027-01-10"
}
```

### Expiry reminder logic

| Days remaining | Status |
| --- | --- |
| Less than 0 | EXPIRED |
| 0 | EXPIRES_TODAY |
| 1–15 | EXPIRING_SOON |
| More than 15 | No reminder |

## Project Structure

```text
AutoSync/
├── backend/
│   ├── src/main/java/com/autosync/backend/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── enums/
│   │   ├── exception/
│   │   ├── repository/
│   │   └── service/
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
├── frontend/
│   ├── src/
│   │   ├── api/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── utils/
│   │   ├── App.jsx
│   │   ├── main.jsx
│   │   └── index.css
│   ├── package.json
│   └── vite.config.js
└── README.md
```

## Getting Started

### Prerequisites

- JDK 21
- MySQL Server
- Node.js (a version compatible with the project's Vite version) and npm
- Git (optional)

### 1. Database setup

Start MySQL Server and execute the following in MySQL Workbench:

```sql
CREATE DATABASE IF NOT EXISTS autosync;
```

### 2. Backend setup

Configure `backend/src/main/resources/application.properties`:

```properties
spring.application.name=backend
spring.datasource.url=jdbc:mysql://localhost:3306/autosync
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080
```

From the project root, open PowerShell and run:

```powershell
cd backend
$env:DB_PASSWORD = "your_mysql_password"
.\mvnw.cmd spring-boot:run
```

Alternatively, run the generated Spring Boot application class in IntelliJ IDEA after configuring the `DB_PASSWORD` environment variable in its run configuration.

Hibernate automatically creates or updates the vehicle table.

Backend URL: `http://localhost:8080`

### 3. Frontend setup

Open another terminal from the project root:

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173` in your browser.

Keep both servers and MySQL running. The backend CORS configuration allows requests from `http://localhost:5173`.

## Scope and Limitations

AutoSync is designed as a single-owner, local college project. It does not implement authentication or authorization and should not be exposed publicly without appropriate access controls. Expiry reminders are displayed in the dashboard rather than sent via email or SMS.

## Future Enhancements

- User authentication and role-based access control
- Vehicle image uploads
- Maintenance and service history
- Email notifications for upcoming expirations
- Inventory export to CSV

---

Developed as a college Java full-stack development project.
