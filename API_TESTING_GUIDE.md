# Akasa Food Ordering Platform - API Testing Guide

## ✅ Application Status
**Successfully Running!** The application has been compiled and tested. All database tables were created successfully.

## 🚀 How to Run the Application

### Method 1: Using Maven
```powershell
mvn spring-boot:run
```

### Method 2: Using JAR
```powershell
java -jar target/food-ordering-platform-1.0.0.jar
```

The application will start on **http://localhost:8080**

---

## 📋 API Endpoints

### 1. Authentication APIs

#### Register New User
```http
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "name": "Rakesh Kumar",
  "email": "rakesh@example.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "id": 1,
    "email": "rakesh@example.com",
    "name": "Rakesh Kumar"
  }
}
```

#### Login
```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "email": "rakesh@example.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "id": 1,
    "email": "rakesh@example.com",
    "name": "Rakesh Kumar"
  }
}
```

---

### 2. Category APIs

#### Get All Categories
```http
GET http://localhost:8080/api/categories
Authorization: Bearer YOUR_JWT_TOKEN
```

**Response:**
```json
{
  "success": true,
  "message": "Categories retrieved successfully",
  "data": [
    {
      "id": 1,
      "name": "Beverages",
      "description": "Hot and cold drinks"
    }
  ]
}
```

---

### 3. Item/Food APIs

#### Get All Available Items
```http
GET http://localhost:8080/api/items
Authorization: Bearer YOUR_JWT_TOKEN
```

#### Get Items by Category
```http
GET http://localhost:8080/api/items/category/1
Authorization: Bearer YOUR_JWT_TOKEN
```

#### Get Items by Type (VEG/NON_VEG)
```http
GET http://localhost:8080/api/items/type/VEG
Authorization: Bearer YOUR_JWT_TOKEN
```

#### Search Items
```http
GET http://localhost:8080/api/items/search?keyword=coffee
Authorization: Bearer YOUR_JWT_TOKEN
```

#### Get Item by ID
```http
GET http://localhost:8080/api/items/1
Authorization: Bearer YOUR_JWT_TOKEN
```

---

### 4. Cart APIs

#### Add Item to Cart
```http
POST http://localhost:8080/api/cart/add
Authorization: Bearer YOUR_JWT_TOKEN3dx 
Content-Type: application/json

{
  "itemId": 1,
  "quantity": 2
}
```

#### Get Cart
```http
GET http://localhost:8080/api/cart
Authorization: Bearer YOUR_JWT_TOKEN
```

**Response:**
```json
{
  "success": true,
  "message": "Cart retrieved successfully",
  "data": {
    "cartItems": [
      {
        "id": 1,
        "itemName": "Coffee",
        "quantity": 2,
        "price": 50.00,
        "totalPrice": 100.00
      }
    ],
    "totalAmount": 100.00
  }
}
```

---

### 5. Order APIs

#### Checkout (Create Order)
```http
POST http://localhost:8080/api/orders/checkout
Authorization: Bearer YOUR_JWT_TOKEN
```

**Response:**
```json
{
  "success": true,
  "message": "Order placed successfully",
  "data": {
    "id": 1,
    "orderNumber": "ORD-1730000000000",
    "totalAmount": 100.00,
    "status": "PENDING",
    "deliveryStatus": "PREPARING",
    "orderDate": "2025-11-06T21:00:00",
    "items": [
      {
        "id": 1,
        "itemName": "Coffee",
        "quantity": 2,
        "price": 50.00,
        "totalPrice": 100.00
      }
    ]
  }
}
```

#### Get My Orders
```http
GET http://localhost:8080/api/orders/my-orders
Authorization: Bearer YOUR_JWT_TOKEN
```

#### Get Order by ID
```http
GET http://localhost:8080/api/orders/1
Authorization: Bearer YOUR_JWT_TOKEN
```

---

## 🧪 Testing with Postman

### Step 1: Register a User
1. Open Postman
2. Create a POST request to `http://localhost:8080/api/auth/register`
3. Set Body → raw → JSON
4. Paste the registration JSON
5. Send request
6. **Copy the token from response**

### Step 2: Use Token for Other APIs
1. For all other APIs, go to Headers tab
2. Add: `Authorization: Bearer YOUR_TOKEN_HERE`
3. Replace `YOUR_TOKEN_HERE` with the actual token

### Step 3: Test the Flow
1. **Register** → Get token
2. **Get Categories** → See available categories
3. **Get Items** → Browse food items
4. **Add to Cart** → Add items with quantities
5. **Get Cart** → View cart with total
6. **Checkout** → Create order (this will deduct stock)
7. **Get My Orders** → See order history

---

## 🗄️ Database Tables Created

The application automatically created these tables:
- ✅ `users` - User accounts
- ✅ `categories` - Food categories (Beverages, Snacks, etc.)
- ✅ `items` - Food items with prices and stock
- ✅ `carts` - Shopping carts
- ✅ `cart_items` - Items in each cart
- ✅ `orders` - Placed orders
- ✅ `order_items` - Items in each order

---

## 📊 Sample Data

The `data.sql` file contains sample data:
- 6 Categories (Beverages, Snacks, Main Course, Desserts, Fruits, Breads)
- 25 Food Items (Coffee, Tea, Sandwich, Burger, Ice Cream, etc.)

---

## ✨ Key Features Implemented

1. ✅ **User Registration & Authentication** with JWT
2. ✅ **Browse Items** by category, type (VEG/NON_VEG), search
3. ✅ **Shopping Cart** with add/view functionality
4. ✅ **Stock Management** - Validates stock before checkout
5. ✅ **Order Placement** - Creates order and deducts inventory
6. ✅ **Order History** - View past orders
7. ✅ **Multi-device Support** - JWT token works across devices
8. ✅ **Security** - Password encryption with BCrypt
9. ✅ **Input Validation** - Email format, required fields
10. ✅ **Error Handling** - Global exception handler

---

## 🔧 Configuration

**Database:** `akasa_food_ordering`  
**Port:** 8080  
**JWT Secret:** akasaFoodOrderingSecretKeyForJWTTokenGeneration2024  
**JWT Expiration:** 24 hours

---

## 📝 Notes

- Token expires after 24 hours - you'll need to login again
- Stock is automatically deducted when order is placed
- Items become unavailable when stock reaches 0
- All prices are in INR (Indian Rupees)

---

## 🎯 Assignment Completion Status

| Requirement | Status |
|------------|--------|
| User Registration & Authentication | ✅ Complete |
| Browse Food Items | ✅ Complete |
| Filter by Category | ✅ Complete |
| Filter by Type (VEG/NON_VEG) | ✅ Complete |
| Add Items to Cart | ✅ Complete |
| View Cart with Total | ✅ Complete |
| Stock Validation | ✅ Complete |
| Place Order (Checkout) | ✅ Complete |
| Order History | ✅ Complete |
| Stock Management | ✅ Complete |
| Multi-device Support | ✅ Complete (via JWT) |
| Database Integration | ✅ Complete (MySQL) |
| Security | ✅ Complete (BCrypt + JWT) |

**All requirements successfully implemented!** 🎉
