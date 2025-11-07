# Akasa Air Food Ordering Platform

A comprehensive food ordering platform built with Java Spring Boot and MySQL, designed for Akasa Air to manage in-flight food orders.

## 🚀 Features

### User Management
- ✅ User registration with email and password
- ✅ Secure authentication using JWT tokens
- ✅ Multi-device login support

### Item Inventory Management
- ✅ Browse items by category (Beverages, Snacks, Main Course, Desserts, Fruits, Breads)
- ✅ Filter items by type (All, Fruit, Vegetable, Non-veg, Breads)
- ✅ Search items by name
- ✅ Real-time stock availability checking

### Shopping Cart
- ✅ Add items to cart with quantity selection
- ✅ Update item quantities in cart
- ✅ Remove items from cart
- ✅ Stock availability validation
- ✅ Multi-device cart persistence
- ✅ Saved cart history across sessions

### Order Processing
- ✅ Checkout with stock validation
- ✅ Automatic inventory deduction on successful checkout
- ✅ Order confirmation with unique order number
- ✅ Order history tracking
- ✅ Delivery status tracking
- ✅ Item availability notifications during checkout

## 🛠️ Technology Stack

- **Backend Framework**: Spring Boot 3.1.5
- **Language**: Java 17
- **Database**: MySQL 8.0
- **Security**: Spring Security with JWT
- **ORM**: Spring Data JPA (Hibernate)
- **Build Tool**: Maven
- **Additional Libraries**:
  - Lombok (Code generation)
  - JWT (JSON Web Tokens)
  - Jakarta Validation

## 📋 Prerequisites

Before running this application, make sure you have:

- Java 17 or higher installed
- MySQL 8.0 or higher installed and running
- Maven 3.6 or higher
- An IDE (IntelliJ IDEA, Eclipse, or VS Code)

## ⚙️ Setup Instructions

### 1. Database Configuration

Create a MySQL database:
```sql
CREATE DATABASE akasa_food_ordering;
```

Update database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/akasa_food_ordering?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password_here
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

Or run directly from your IDE by executing the `FoodOrderingApplication.java` main class.

The application will start on `http://localhost:8080`

### 4. Initialize Sample Data (Optional)

The application includes a `data.sql` file with sample categories and food items. To use it:

1. Make sure `spring.jpa.hibernate.ddl-auto=update` in application.properties
2. Uncomment this line in application.properties if needed:
   ```properties
   spring.sql.init.mode=always
   ```

## 📚 API Documentation

### Authentication APIs

#### Register User
```http
POST /api/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

#### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "type": "Bearer",
    "userId": 1,
    "email": "john@example.com",
    "name": "John Doe"
  }
}
```

### Item APIs (Public)

#### Get All Items
```http
GET /api/items
```

#### Get Item by ID
```http
GET /api/items/{id}
```

#### Get Items by Category
```http
GET /api/items/category/{categoryId}
```

#### Get Items by Type
```http
GET /api/items/type/{type}
```
Types: `ALL`, `FRUIT`, `VEGETABLE`, `NON_VEG`, `BREADS`

#### Search Items
```http
GET /api/items/search?query=chicken
```

#### Get All Categories
```http
GET /api/categories
```

### Cart APIs (Requires Authentication)

**Note:** Include JWT token in header: `Authorization: Bearer {token}`

#### Add Item to Cart
```http
POST /api/cart/add
Content-Type: application/json
Authorization: Bearer {token}

{
  "itemId": 1,
  "quantity": 2,
  "sessionId": "device-123" // Optional for multi-device support
}
```

#### Get Cart
```http
GET /api/cart?sessionId=device-123
Authorization: Bearer {token}
```

#### Update Cart Item Quantity
```http
PUT /api/cart/item/{cartItemId}?quantity=3
Authorization: Bearer {token}
```

#### Remove Item from Cart
```http
DELETE /api/cart/item/{cartItemId}
Authorization: Bearer {token}
```

#### Clear Cart
```http
DELETE /api/cart/clear?sessionId=device-123
Authorization: Bearer {token}
```

### Order APIs (Requires Authentication)

#### Checkout
```http
POST /api/orders/checkout?sessionId=device-123
Authorization: Bearer {token}
```

**Response:**
```json
{
  "success": true,
  "message": "Order placed successfully",
  "data": {
    "id": 1,
    "orderNumber": "ORD1699234567890",
    "totalAmount": 450.00,
    "status": "CONFIRMED",
    "deliveryStatus": "NOT_DELIVERED",
    "orderDate": "2024-11-06T10:30:00",
    "items": [...]
  }
}
```

#### Get Order History
```http
GET /api/orders/history
Authorization: Bearer {token}
```

#### Get Order by ID
```http
GET /api/orders/{orderId}
Authorization: Bearer {token}
```

#### Get Order by Order Number
```http
GET /api/orders/number/{orderNumber}
Authorization: Bearer {token}
```

## 🔐 Security Features

- **Password Encryption**: Uses BCrypt for secure password hashing
- **JWT Authentication**: Stateless authentication with 24-hour token expiration
- **Authorization**: Protected endpoints require valid JWT tokens
- **CORS**: Configured for cross-origin requests

## 🎯 Key Business Logic

### Stock Management
- Real-time stock availability checking
- Automatic inventory deduction on successful orders
- Items marked as unavailable when stock reaches zero
- Stock validation during cart operations

### Multi-Device Support
- Users can maintain separate carts on different devices using sessionId
- Cart persistence across login sessions
- Previous cart items available when user logs in from any device

### Order Processing
1. Validates all cart items for availability and stock
2. Creates order with unique order number
3. Deducts inventory for ordered items
4. Clears the cart after successful order
5. Provides detailed error messages for unavailable items

## 📁 Project Structure

```
src/main/java/com/akasa/
├── config/              # Configuration classes (Security)
├── controller/          # REST API controllers
├── dto/                 # Data Transfer Objects
├── entity/              # JPA entities
├── repository/          # Spring Data JPA repositories
├── security/            # Security components (JWT, UserDetails)
├── service/             # Business logic layer
└── FoodOrderingApplication.java
```

## 🧪 Testing the Application

### Using Postman or cURL

1. **Register a user**
2. **Login to get JWT token**
3. **Browse items** (no auth required)
4. **Add items to cart** (with auth token)
5. **Checkout** (with auth token)
6. **View order history** (with auth token)

### Sample cURL Commands

```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@test.com","password":"test123"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"test@test.com","password":"test123"}'

# Get Items (replace {token} with actual token)
curl -X GET http://localhost:8080/api/items \
  -H "Authorization: Bearer {token}"

# Add to Cart
curl -X POST http://localhost:8080/api/cart/add \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{"itemId":1,"quantity":2}'
```

## 🐛 Error Handling

The application provides comprehensive error messages:
- Invalid credentials
- Item not found
- Insufficient stock
- Unauthorized access
- Validation errors

## 📝 License

This project is developed for Akasa Air assignment purposes.

## 👨‍💻 Developer Notes

- The application uses Hibernate's `ddl-auto=update` to automatically create/update database schema
- JWT secret key should be changed in production
- Database credentials should be externalized using environment variables in production
- Consider adding rate limiting and additional security measures for production deployment

## 🤝 Support

For any queries or issues, please contact the development team.

---

**Built with ❤️ for Akasa Air**
