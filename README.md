# 📦 Inventory Management API

A RESTful API built with **Spring Boot** for managing product inventory. It supports creating products, tracking stock levels, performing stock-in/stock-out operations, and maintaining a full transaction history.

---

## 🛠️ Tech Stack

- **Java**
- **Spring Boot**
- **Spring Data JPA**
- **Jakarta Validation**
- **Lombok**
- **MySQL** (or any JPA-compatible database)

---

## 🚀 Getting Started

### Prerequisites

- Java
- Maven
- A running database instance (MySQL)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/Inventory-Management-API.git
   cd Inventory-Management-API
   ```

2. **Configure the database** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/inventory_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The API will be available at `http://localhost:8080`.

---

## 📡 API Endpoints

Base URL: `/api/products`

### Product Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/products` | Create a new product |
| `GET` | `/api/products` | Get all products |
| `GET` | `/api/products/{productId}` | Get a product by ID |

### Stock Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/products/{productId}/stock-in` | Add stock to a product |
| `POST` | `/api/products/{productId}/stock-out` | Remove stock from a product |
| `GET` | `/api/products/{productId}/stock` | Get current stock level |
| `GET` | `/api/products/{productId}/transactions` | Get transaction history |

---

## 📋 Request & Response Examples

### Create a Product

**POST** `/api/products`

**Request Body:**
```json
{
  "name": "Wireless Mouse",
  "description": "Ergonomic wireless mouse with USB receiver",
  "price": 29.99
}
```

**Response:**
```json
{
  "id": 1,
  "name": "Wireless Mouse",
  "description": "Ergonomic wireless mouse with USB receiver",
  "price": 29.99,
  "currentStock": 0
}
```

---

### Get All Products

**GET** `/api/products`

**Response:**
```json
[
  {
    "id": 1,
    "name": "Wireless Mouse",
    "description": "Ergonomic wireless mouse with USB receiver",
    "price": 29.99,
    "currentStock": 50
  }
]
```

---

### Stock In

**POST** `/api/products/{productId}/stock-in`

**Request Body:**
```json
{
  "quantity": 50
}
```

**Response:**
```
Stock added successfully
```

---

### Stock Out

**POST** `/api/products/{productId}/stock-out`

**Request Body:**
```json
{
  "quantity": 10
}
```

**Response:**
```
Stock removed successfully
```

> ⚠️ Returns `400 Bad Request` if the requested quantity exceeds current stock.

---

### Get Transaction History

**GET** `/api/products/{productId}/transactions`

**Response:**
```json
[
  {
    "id": 1,
    "productId": 1,
    "transactionType": "IN",
    "quantity": 50,
    "createdAt": "2024-01-15T10:30:00"
  },
  {
    "id": 2,
    "productId": 1,
    "transactionType": "OUT",
    "quantity": 10,
    "createdAt": "2024-01-15T11:00:00"
  }
]
```

---

## ✅ Validation Rules

| Field | Rule |
|-------|------|
| `name` | Required, cannot be blank |
| `price` | Required, must be a positive number |
| `quantity` | Required, minimum value of 1 |

---

## ⚠️ Error Handling

All errors are handled globally and return descriptive messages.

| Scenario | HTTP Status | Message |
|----------|-------------|---------|
| Product not found | `404 Not Found` | `Resource not found` |
| Invalid quantity (< 1) | `400 Bad Request` | `Quantity must be greater than 0` |
| Insufficient stock | `400 Bad Request` | `Insufficient stock` |

---

## 🗂️ Project Structure

```
src/main/java/com/example/Inventory_Management_API/
├── controller/
│   └── ProductController.java
├── service/
│   └── ProductService.java
├── repository/
│   ├── ProductRepo.java
│   └── TransactionRepo.java
├── entity/
│   ├── Product.java
│   └── StockTransaction.java
├── dto/
│   ├── ProductRequest.java
│   ├── ProductResponse.java
│   ├── StockRequest.java
│   └── StockResponse.java
├── enums/
│   └── TransactionType.java
└── exception/
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

---

## 📌 Notes

- All stock operations are **transactional** — if saving a transaction record fails, the stock update is rolled back automatically.
- Stock can never go below `0`. Any attempt to remove more than the available stock will be rejected.
- Transaction history records both `IN` (stock added) and `OUT` (stock removed) operations with timestamps.

---
