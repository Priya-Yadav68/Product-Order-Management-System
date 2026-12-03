# Product Management & Order Processing System

## 1. Project Overview

This is a backend application developed using Spring Boot and PostgreSQL.

The application provides product management, inventory management, shopping cart, address management and order processing functionality.

It also uses Spring Security for role-based access control.

## 2. Technologies Used

- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Security
- Spring Validation
- PostgreSQL
- Maven
- Postman
- Eclipse IDE

## 3. Implemented Features

### Authentication
- User Registration
- User Login
- Password encryption using BCryptPasswordEncoder

### Role-Based Authorization
Three roles are configured:
- USER
- ADMIN
- SUPER_ADMIN

### Category Management
- Add Category
- View All Categories

### Product Management
- Add Product
- View All Active Products
- View Products by Category
- Update Product
- Enable or Disable Product

### Inventory Management
- Store product quantity
- Update inventory quantity
- Reduce inventory after successful order
- Check available stock before checkout

### Cart Management
- Add Product to Cart
- View Cart
- Update Cart Item Quantity
- Remove Cart Item

### Address Management
- Add Delivery Address
- View User Addresses

### Order Management
- Place Order
- Check Product Availability
- Calculate Total Order Amount
- Reduce Inventory After Successful Order
- Clear Cart After Successful Order
- View Order History

## 4. Project Structure

The project follows a layered architecture:

- config – Security and password configuration
- controller – REST API endpoints
- dto – Data Transfer Objects
- entity – Database entities
- exception – Custom and global exception handling
- repository – Database operations
- service – Business logic

## 5. Database Configuration

### Create PostgreSQL Database

```sql
CREATE DATABASE product_order_db;
```

### Configure application.properties

```properties
spring.application.name=Product-order-management

spring.datasource.url=jdbc:postgresql://localhost:5432/product_order_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

Replace the username and password with your PostgreSQL credentials.

### Run the Application

1. Import the project into Eclipse as an Existing Maven Project.
2. Configure Java 17.
3. Update Maven dependencies.
4. Create the PostgreSQL database.
5. Update database credentials.
6. Run ProductOrderManagementApplication.java as a Spring Boot App.

Application URL:

http://localhost:8080

## 6. Database Schema

The application contains the following tables:

| Table | Purpose |
|---|---|
| users | Stores user details |
| roles | Stores user roles |
| user_roles | Maps users with roles |
| categories | Stores product categories |
| products | Stores product details |
| inventory | Stores product stock |
| cart | Stores user cart |
| cart_items | Stores cart products |
| addresses | Stores delivery addresses |
| orders | Stores order details |
| order_items | Stores ordered products |

### Entity Relationships

- User and Role – Many-to-Many
- Category and Product – One-to-Many
- Product and Inventory – One-to-One
- User and Cart – One-to-One
- Cart and CartItem – One-to-Many
- CartItem and Product – Many-to-One
- User and Address – One-to-Many
- User and Order – One-to-Many
- Order and OrderItem – One-to-Many
- OrderItem and Product – Many-to-One
- Order and Address – Many-to-One

## 7. API Endpoints

Base URL: `http://localhost:8080`

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register User |
| POST | /api/auth/login | Login User |
Login API verifies user credentials.
Protected APIs use HTTP Basic Authentication
### Category

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/categories | Add Category |
| GET | /api/categories | View All Categories |

### Product

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/products | Add Product |
| GET | /api/products | Get Active Products |
| GET | /api/products/category/{categoryId} | Get Products by Category |
| PUT | /api/products/{id} | Update Product |
| PATCH | /api/products/{id}/status | Enable or Disable Product |

### Cart

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/cart/add | Add Product to Cart |
| GET | /api/cart/{userId} | View Cart |
| PUT | /api/cart/update | Update Cart Item |
| DELETE | /api/cart/remove | Remove Cart Item |

### Address

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/addresses/{userId} | Add Address |
| GET | /api/addresses/{userId} | View Addresses |

### Orders

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/orders/checkout | Place Order |
| GET | /api/orders/history/{userId} | View Order History |

## 8. Sample API Requests

### 1. Register User

POST `/api/auth/register`

```json
{
    "name": "Priya",
    "email": "priya@example.com",
    "password": "password123"
}
```

### 2. Login User

POST `/api/auth/login`

```json
{
    "email": "priya@example.com",
    "password": "password123"
}
```

### 3. Add Category

POST `/api/categories`

```json
{
    "name": "Electronics",
    "description": "Electronic products"
}
```

### 4. Add Product

POST `/api/products`

```json
{
    "name": "Laptop",
    "description": "Dell Laptop",
    "price": 55000,
    "categoryId": 1,
    "quantity": 10
}
```

### 5. Update Product

PUT `/api/products/1`

```json
{
    "name": "Dell Laptop",
    "description": "Updated Laptop",
    "price": 60000,
    "categoryId": 1,
    "quantity": 15
}
```

### 6. Add Product to Cart

POST `/api/cart/add?userId=1&productId=1&quantity=2`

### 7. Add Address

POST `/api/addresses/1`

```json
{
    "fullName": "Priya Yadav",
    "phone": "9876543210",
    "addressLine": "Navi Mumbai"
}
```

### 8. Place Order

POST `/api/orders/checkout?userId=1&addressId=1`

### 9. View Order History

GET `/api/orders/history/1`

## 9. Security

- Spring Security for authentication and authorization.
- BCryptPasswordEncoder for password encryption.
- HTTP Basic Authentication for protected APIs.
- Role-based access using USER, ADMIN and SUPER_ADMIN.
- Public access to registration and login endpoints.

## 10. Exception Handling and Validation

- Custom ResourceNotFoundException.
- Global exception handling using RestControllerAdvice.
- Request validation using Jakarta Validation annotations.

## 11. GitHub Repository

https://github.com/Priya-Yadav68/Product-Order-Management-System