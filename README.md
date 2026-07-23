# 🚀 TravelHub – Microservices Based Travel Booking System

TravelHub is a **Microservices-based Travel Booking System** developed using **Java, Spring Boot, Spring Data JPA, REST APIs, Thymeleaf, and MySQL**.

The repository contains **two independent Spring Boot applications** that communicate using **REST APIs**.

- 🚆 **IRCTC Railway Booking Service**
- ✈️ **TravelHub (MakeMyTrip) Service**

The TravelHub application acts as a **service consumer**, while the IRCTC application works as a **REST API provider**. This project demonstrates **microservices-style communication** between two Spring Boot applications.

---

# 📌 Repository Structure

```
TravelHub-Microservices
│
├── IRCTCTICKETBOOKING
│
│   ├── controller
│   ├── entity
│   ├── repo
│   ├── service
│   └── application.properties
│
└── MAKE_MY_TRIP
    │
    ├── binding
    ├── controller
    ├── service
    ├── templates
    └── application.properties
```

---

# 🏗️ Microservices Architecture

```
                    User
                      │
                      ▼
          TravelHub (MakeMyTrip)
          Spring Boot Application
                      │
        REST API Communication
                      │
                      ▼
        IRCTC Railway Booking API
          Spring Boot Application
                      │
                      ▼
               MySQL Database
```

---

# 🛠️ Technologies Used

## Backend

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- REST APIs

## Frontend

- Thymeleaf
- HTML
- CSS

## Database

- MySQL

## Build Tool

- Maven

## API Testing

- Postman

## Version Control

- Git
- GitHub

---

# 🚆 Project 1 – IRCTC Railway Booking API

The **IRCTCTICKETBOOKING** project is an independent REST API responsible for handling railway ticket bookings.

### Features

- Railway Ticket Booking
- View All Booked Tickets
- REST API Development
- Spring Data JPA
- MySQL Integration
- Layered Architecture

### Project Structure

```
IRCTCTICKETBOOKING
│
├── controller
│     └── IrctcController.java
│
├── entity
│     ├── Passenger.java
│     └── Ticket.java
│
├── repo
│     └── IrctcRepo.java
│
├── service
│     ├── IrctcService.java
│     └── IrctcServiceImpl.java
│
└── resources
```

### REST APIs

```
POST /irctc/book
```

Book Railway Ticket

```
GET /irctc/view
```

View All Tickets

---

# ✈️ Project 2 – TravelHub (MakeMyTrip)

The **MAKE_MY_TRIP** project is a Spring Boot web application that provides a user-friendly interface for railway ticket booking.

Instead of directly accessing the database, it communicates with the **IRCTC Railway Booking API** through REST APIs.

### Features

- Book Railway Ticket
- View Ticket Details
- Spring MVC
- Thymeleaf UI
- REST API Consumption
- Microservices Communication

### Project Structure

```
MAKE_MY_TRIP
│
├── binding
│     ├── Passenger.java
│     └── Ticket.java
│
├── controller
│     └── MakeMyTripController.java
│
├── service
│     ├── AppConfig.java
│     └── MakeMyTripService.java
│
└── templates
      ├── BookTicket.html
      └── ViewTicket.html
```

---

# 🔄 Communication Flow

```
        User
         │
         ▼
 TravelHub UI
(Spring Boot MVC)
         │
         │ REST Call
         ▼
IRCTC Booking API
(Spring Boot REST)
         │
         ▼
      MySQL
         │
         ▼
 Ticket Response
         │
         ▼
 TravelHub UI
```

---

# 💾 Database

The **IRCTC Booking Service** stores ticket information in MySQL.

Main Entity:

- Ticket

Passenger information received from TravelHub is converted into a Ticket object and persisted in the database.

---

# ▶️ Running the Projects

## Step 1

Clone the repository

```bash
git clone https://github.com/your-username/TravelHub-Microservices.git
```

---

## Step 2

Import **both Spring Boot projects** into Spring Tool Suite or IntelliJ IDEA.

---

## Step 3

Configure MySQL in the **IRCTCTICKETBOOKING** project.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/irctc_db
spring.datasource.username=root
spring.datasource.password=your_password
```

---

## Step 4

Start the applications in the following order:

1. IRCTCTICKETBOOKING
2. MAKE_MY_TRIP

---

## Step 5

Open

```
http://localhost:8080/
```

Book tickets using the TravelHub application.

---

# 🚀 Future Enhancements

- Flight Booking Service
- Hotel Booking Service
- Bus Booking Service
- Payment Gateway Integration
- Email Notification
- Spring Security with JWT
- API Gateway
- Service Discovery (Eureka)
- Docker
- Swagger Documentation

---

# 👨‍💻 Author

**Bandaru Sai Tulasi Ram**

**Java Full Stack Developer**

### Skills

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- REST APIs
- MySQL
- Thymeleaf
- Maven
- Git
- GitHub
- Postman

---

⭐ If you found this project helpful, don't forget to **Star** the repository!
