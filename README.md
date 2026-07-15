# 🛒 ShopGenius AI - E-Commerce Microservices Platform

<div align="center">

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.5-6DB33F?style=for-the-badge&logo=spring-boot)
![React](https://img.shields.io/badge/React-18-61DAFB?style=for-the-badge&logo=react)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-4169E1?style=for-the-badge&logo=postgresql)
![Microservices](https://img.shields.io/badge/Microservices-Architecture-FF6B6B?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

**A modern, scalable e-commerce platform built with Spring Boot Microservices, React, and PostgreSQL**

[Features](#-features) • [Tech Stack](#-tech-stack) • [Architecture](#-architecture) • [Installation](#-installation) • [API Endpoints](#-api-endpoints) • [Screenshots](#-screenshots)

</div>

---

##  Table of Contents

- [About](#-about)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Prerequisites](#-prerequisites)
- [Installation](#-installation)
- [Project Structure](#-project-structure)
- [API Endpoints](#-api-endpoints)
- [Screenshots](#-screenshots)
- [Contributing](#-contributing)
- [Author](#-author)

---

## 📖 About

**ShopGenius AI** is a full-stack e-commerce platform featuring a microservices architecture with real-time cart management, order processing, AI-powered review summaries, and JWT-based authentication. Built for scalability and performance.

---

##  Features

### Core Features
- ✅ **Microservices Architecture** - Separated services for better scalability
- ✅ **Real-Time Shopping Cart** - Add to cart, quantity management, persistent storage
- ✅ **Complete Order Management** - Checkout, order placement, order history
- ✅ **User Authentication** - JWT-based secure authentication & authorization
- ✅ **Product Reviews & Ratings** - 5-star rating system with AI summaries
- ✅ **Responsive UI** - Modern design with Tailwind CSS
- ✅ **Event-Driven Architecture** - RabbitMQ for asynchronous communication
- ✅ **Database Persistence** - PostgreSQL with JPA/Hibernate

### Advanced Features
- 🔥 **API Gateway** - Centralized routing with Spring Cloud Gateway
- 🔥 **CORS Configuration** - Secure cross-origin requests
- 🔥 **Error Handling** - Global exception handling with proper responses
-  **Health Checks** - Actuator endpoints for monitoring

---

## 🛠️ Tech Stack

### Frontend
<div align="left">
  
| Technology | Version | Purpose |
|------------|---------|---------|
| **React** | 18 | UI Library |
| **Vite** | Latest | Build Tool |
| **Tailwind CSS** | Latest | Styling |
| **Axios** | Latest | HTTP Client |
| **React Router** | Latest | Routing |

</div>

### Backend
<div align="left">

| Technology | Version | Purpose |
|------------|---------|---------|
| **Spring Boot** | 3.3.5 | Framework |
| **Spring Cloud** | 2023.0.3 | Microservices |
| **Spring Security** | 6.1 | JWT Authentication |
| **Spring Data JPA** | 3.3 | ORM |
| **PostgreSQL** | 18 | Database |
| **RabbitMQ** | Latest | Message Queue |

</div>

### DevOps & Tools
- Maven (Build Tool)
- Docker (Containerization)
- Git & GitHub (Version Control)

---

## 📐 Architecture
─────────────────────────────────────────────────────────────┐
│ CLIENT LAYER │
│ ┌─────────────────┐ │
│ │ React Frontend │ │
│ │ (Port 5173) │ │
│ └────────┬────────┘ │
└───────────┼──────────────────────────────────────────────────┘
│ HTTP/REST
▼
┌─────────────────────────────────────────────────────────────┐
│ GATEWAY LAYER │
│ ┌─────────────────┐ │
│ │ API Gateway │ ← Spring Cloud Gateway │
│ │ (Port 8080) │ - Routing │
│ └────────┬────────┘ - Load Balancing │
│ │ - Security │
└───────────┼──────────────────────────────────────────────────
│
┌──────┴──────┬────────────────────────┬──────────┐
▼ ▼ ▼ ▼ ▼
┌─────────┐ ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────┐
│ Product │ │ Order │ │ Review │ │ AI │ │ User │
│ Service │ │ Service │ │ Service │ │ Service │ │ Service │
│ :8081 │ │ :8082 │ │ :8083 │ │ :8085 │ │ :8084 │
└────┬────┘ └────┬─────┘ └────┬─────┘ ────┬─────┘ └────┬─────┘
│ │ │ │ │
└────────────┴─────────────┴─────────────────────────┘
│
┌─────▼──────┐
│ PostgreSQL │
│ Database │
└────────────┘


---

## 📋 Prerequisites

Before running this application, ensure you have the following installed:

| Software | Version | Download Link |
|----------|---------|---------------|
| **Java** | 17+ | [Adoptium](https://adoptium.net/) |
| **Node.js** | 18+ | [Node.js](https://nodejs.org/) |
| **PostgreSQL** | 18+ | [PostgreSQL](https://www.postgresql.org/download/) |
| **Maven** | 3.8+ | [Maven](https://maven.apache.org/download.cgi) |
| **RabbitMQ** | Latest | [RabbitMQ](https://www.rabbitmq.com/download.html) |

---

## 🚀 Installation

### 1. Clone the Repository

```bash
git clone https://github.com/chandrapariwar/shopgenius-ai.git
cd shopgenius-ai

2.  Database Setup
-- Create database
CREATE DATABASE shopgenius;

-- Verify creation
\c shopgenius;

3. Configure Database Connection
Update application.properties in each service:
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/shopgenius
spring.datasource.username=postgres
spring.datasource.password=your_password_here

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

4. Start Backend Services
Open 5 separate terminals:

Terminal 1 - API Gateway:
cd shopgenius-api-gateway
mvn spring-boot:run

Terminal 2 - Product Service:
cd shopgenius-product-service
mvn spring-boot:run

Terminal 3 - Order Service:
cd shopgenius-order-service
mvn spring-boot:run

Terminal 4 - Review Service:
cd shopgenius-review-service
mvn spring-boot:run

Terminal 5 - AI Service:
cd shopgenius-ai-service
mvn spring-boot:run

5. Start Frontend
Open another terminal:
cd shopgenius-frontend
npm install
npm run dev

6. Access the Application

Service                  URL
Frontend             http://localhost:5173
API Gateway          http://localhost:8080
Product Service      http://localhost:8081
Order Service        http://localhost:8082
Review Service       http://localhost:8083

Project Structure

shopgenius-ai/
│
├── shopgenius-api-gateway/          # API Gateway (Port 8080)
│   ├── src/main/java/...
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
├── shopgenius-product-service/      # Product Service (Port 8081)
│   ├── src/main/java/com/shopgenius/product/
│   │   ├── controller/
│   │   ├── entity/
│   │   ├── repository/
│   │   └── service/
│   └── pom.xml
│
├── shopgenius-order-service/        # Order Service (Port 8082)
│   ├── src/main/java/com/shopgenius/order/
│   │   ├── controller/
│   │   ├── entity/
│   │   ├── repository/
│   │   └── service/
│   └── pom.xml
│
── shopgenius-review-service/       # Review Service (Port 8083)
│   └── pom.xml
│
├── shopgenius-ai-service/           # AI Service (Port 8085)
│   ── pom.xml
│
├── shopgenius-user-service/         # User Service (Port 8084)
│   └── pom.xml
│
── shopgenius-common/               # Shared Module
│   └── src/main/java/com/shopgenius/common/
│
├── shopgenius-frontend/             # React Frontend
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── context/
│   │   ── services/
│   ├── public/
│   └── package.json
│
├── pom.xml                          # Parent POM
└── docker-compose.yml               # Docker Configuration

🔑 API Endpoints
Products API

Method         Endpoint          Description
GET           /api/products      Get all products
GET          /api/products/{id}  Get product by ID
POST            /api/products    Create new product
PUT         /api/products/{id}   Update product
DELETE      /api/products/{id}   Delete product

Orders API
Method        Endpoint                        Description
POST         /api/orders                      Place new order
GET          /api/orders/user/{userId}        Get user orders
GET          /api/orders/{id}                 Get order by ID

Reviews API   
 Method                  Endpoint                       Description
GET             /api/reviews/product/{productId}       Get reviews by product
POST            /api/reviews                           Submit new review
PUT             /api/reviews/{id}                       Update review


Authentication API

Method               Endpoint                         Description
POST                 /api/auth/login                  User login
POST                 /api/auth/register               User registration


📸 Screenshots
<div align="center">



🤝 Contributing
Contributions are welcome! Please follow these steps:
1. Fork the repository
git fork https://github.com/chandrapariwar/shopgenius-ai.git

2.Create your feature branch
git checkout -b feature/AmazingFeature

3.Commit your changes
git commit -m 'Add some AmazingFeature'

4.Push to the branch
git push origin feature/AmazingFeature


📄 License
This project is licensed under the MIT License - see the LICENSE file for details.

👨‍💻 Author
<div align="center">

Ankur Kumar Karn
https://github.com/chandrapariwar?spm=a2ty_o01.29997173.0.0.1b8955fb1uyuKg
https://www.linkedin.com/in/ankur-kumar-karn-215341200?spm=a2ty_o01.29997173.0.0.1b8955fb1uyuKg
</div>

🙏 Acknowledgments
Spring Boot Team - For the amazing framework
React Team - For the powerful UI library
PostgreSQL Community - For the robust database
All Contributors - Thank you for your contributions!

⭐ Support
If you found this project helpful, please give it a ⭐ on GitHub!
📬 Connect With Me
karnankur037@gmail.com
https://github.com/chandrapariwar?spm=a2ty_o01.29997173.0.0.1b8955fb1uyuKg
https://www.linkedin.com/in/ankur-kumar-karn-215341200?spm=a2ty_o01.29997173.0.0.1b8955fb1uyuKg

Made with ❤️ using Spring Boot, React & Microservices
Happy Coding! 🚀
