# Sample API Requests – Product Management & Order Processing System

Base URL: `http://localhost:8080`

Protected APIs ke liye Postman mein **Basic Auth** use karein.

## 1. Authentication

### Register User

**POST** `/api/auth/register`

```json
{
  "name": "Priya",
  "email": "priya@example.com",
  "password": "password123"
}
```

### Login User

**POST** `/api/auth/login`

```json
{
  "email": "priya@example.com",
  "password": "password123"
}
```

## 2. Category Management

### Add Category

**POST** `/api/categories`

```json
{
  "name": "Electronics",
  "description": "Electronic products"
}
```

### View All Categories

**GET** `/api/categories`

## 3. Product Management

### Add Product

**POST** `/api/products`

```json
{
  "name": "Laptop",
  "description": "Dell Laptop",
  "price": 55000,
  "categoryId": 1,
  "quantity": 10
}
```

### View Active Products

**GET** `/api/products`

### View Products by Category

**GET** `/api/products/category/1`

### Update Product

**PUT** `/api/products/1`

```json
{
  "name": "Dell Laptop",
  "description": "Updated Laptop",
  "price": 60000,
  "categoryId": 1,
  "quantity": 15
}
```

### Enable or Disable Product

**PATCH** `/api/products/1/status?active=false`

To enable:

`/api/products/1/status?active=true`

## 4. Cart Management

### Add Product to Cart

**POST** `/api/cart/add?userId=1&productId=1&quantity=2`

### View Cart

**GET** `/api/cart/1`

### Update Cart Item

**PUT** `/api/cart/update?userId=1&productId=1&quantity=3`

### Remove Cart Item

**DELETE** `/api/cart/remove?userId=1&productId=1`

## 5. Address Management

### Add Address

**POST** `/api/addresses/1`

```json
{
  "fullName": "Priya Yadav",
  "phone": "9876543210",
  "addressLine": "Navi Mumbai"
}
```

### View User Addresses

**GET** `/api/addresses/1`

## 6. Order Management

### Place Order / Checkout

**POST** `/api/orders/checkout?userId=1&addressId=1`

### View Order History

**GET** `/api/orders/history/1`