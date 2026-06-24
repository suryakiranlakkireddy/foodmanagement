# Order Management System (OMS)
### Mini E-Commerce Backend | Spring Boot + Hibernate + MySQL + JWT

---

## Tech Stack
- **Java 17**
- **Spring Boot 3.2**
- **Spring Security + JWT** (Role-based access)
- **Hibernate / Spring Data JPA**
- **MySQL**
- **Lombok**

---

## Features
- User Registration & Login with JWT Authentication
- Role-based access: **ADMIN** and **CUSTOMER**
- Product CRUD (Admin only for add/update/delete)
- Place Orders with real-time stock deduction
- Order status tracking: PENDING → CONFIRMED → SHIPPED → DELIVERED
- Cancel order with automatic stock restoration
- Global exception handling

---

## Setup

### 1. Database
```sql
CREATE DATABASE oms_db;
```

### 2. Update `application.properties`
```properties
spring.datasource.username=root
spring.datasource.password=yourpassword
```

### 3. Run
```bash
mvn spring-boot:run
```

---

## API Endpoints

### Auth
| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |

**Register Body:**
```json
{
  "name": "Surya",
  "email": "surya@gmail.com",
  "password": "password123",
  "role": "CUSTOMER"
}
```

**Login Body:**
```json
{
  "email": "surya@gmail.com",
  "password": "password123"
}
```

---

### Products
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /api/products/all | Public |
| GET | /api/products/{id} | Public |
| GET | /api/products/category/{category} | Public |
| POST | /api/products/add | ADMIN |
| PUT | /api/products/update/{id} | ADMIN |
| DELETE | /api/products/delete/{id} | ADMIN |

**Add Product Body:**
```json
{
  "name": "iPhone 15",
  "description": "Latest Apple smartphone",
  "price": 79999.0,
  "stock": 100,
  "category": "Electronics"
}
```

---

### Orders
| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /api/orders/place | CUSTOMER |
| GET | /api/orders/my-orders | CUSTOMER |
| GET | /api/orders/{id} | CUSTOMER |
| PUT | /api/orders/cancel/{id} | CUSTOMER |
| GET | /api/orders/admin/all | ADMIN |
| PUT | /api/orders/admin/status/{id}?status=SHIPPED | ADMIN |

**Place Order Body:**
```json
{
  "items": [
    { "productId": 1, "quantity": 2 },
    { "productId": 3, "quantity": 1 }
  ]
}
```

---

## Authorization Header
All protected endpoints require:
```
Authorization: Bearer <your_jwt_token>
```

---

## Project Structure
```
src/main/java/com/surya/oms/
├── controller/       → REST Controllers
├── service/          → Service Interfaces
├── serviceImpl/      → Service Implementations
├── repository/       → JPA Repositories
├── entity/           → JPA Entities (User, Product, Order, OrderItem)
├── dto/              → Request/Response DTOs
├── security/         → JWT Util + Filter
├── config/           → Spring Security Config
└── exception/        → Global Exception Handler
```

---

## Resume Bullet Points
- Built a **Role-Based Order Management System** (Admin/Customer) using Spring Boot, Hibernate, and MySQL with JWT authentication via Spring Security.
- Designed RESTful APIs for product catalog management, order placement, and real-time inventory deduction across 4 normalized entities.
- Implemented order lifecycle tracking (PENDING → CONFIRMED → SHIPPED → DELIVERED) with automatic stock restoration on order cancellation.
- Structured the application using Service-Repository pattern with global exception handling, reducing error handling code by ~40%.
"# foodmanagement" 
