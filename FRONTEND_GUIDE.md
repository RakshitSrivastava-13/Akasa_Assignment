# React Frontend - Complete Guide

## 🎉 Frontend Implementation Complete!

I've successfully created a complete, modern React frontend for the Akasa Food Ordering application with Tailwind CSS styling.

## 📁 Project Structure

```
frontend/
├── index.html                 # HTML entry point
├── package.json              # Dependencies and scripts
├── vite.config.js            # Vite configuration with proxy
├── tailwind.config.js        # Tailwind CSS configuration
├── postcss.config.js         # PostCSS configuration
└── src/
    ├── main.jsx              # React entry point
    ├── App.jsx               # Main app with routing
    ├── index.css             # Tailwind directives & custom styles
    ├── components/
    │   ├── Header.jsx        # Navigation header with cart badge
    │   ├── Layout.jsx        # Page layout wrapper
    │   └── PrivateRoute.jsx  # Protected route wrapper
    ├── context/
    │   ├── AuthContext.jsx   # Authentication state management
    │   └── CartContext.jsx   # Cart state management
    ├── pages/
    │   ├── Login.jsx         # Login page
    │   ├── Register.jsx      # Registration page
    │   ├── Home.jsx          # Menu browsing with filters
    │   ├── Cart.jsx          # Shopping cart
    │   └── Orders.jsx        # Order history
    └── services/
        └── api.js            # API service layer
```

## 🚀 Features Implemented

### Authentication
- ✅ User registration with validation
- ✅ User login with JWT tokens
- ✅ Auto-login after registration
- ✅ Protected routes
- ✅ Logout functionality
- ✅ Token stored in localStorage

### Menu Browsing (Home Page)
- ✅ Display all items in a responsive grid
- ✅ Search functionality by name
- ✅ Filter by category (Starters, Main Course, Desserts, Beverages)
- ✅ Filter by type (VEG/NON_VEG)
- ✅ Item cards with veg/non-veg indicators
- ✅ Add to cart with availability check
- ✅ Price display
- ✅ Modern card-based design

### Shopping Cart
- ✅ View cart items
- ✅ Display item details with quantities
- ✅ Calculate total amount
- ✅ Checkout functionality
- ✅ Empty cart state
- ✅ Automatic cart refresh

### Order Management
- ✅ View order history
- ✅ Order status tracking (PENDING, CONFIRMED, PREPARING, READY, DELIVERED)
- ✅ Order details with items
- ✅ Date/time formatting
- ✅ Color-coded status badges
- ✅ Empty orders state

### UI/UX Features
- ✅ Modern, sleek, professional design
- ✅ Tailwind CSS styling
- ✅ Responsive layout (mobile-friendly)
- ✅ Loading states with spinners
- ✅ Toast notifications for feedback
- ✅ Icon library (react-icons)
- ✅ Cart count badge in header
- ✅ Smooth transitions and hover effects

## 🎨 Design System

### Colors
- Primary: Red theme (#dc2626 - Akasa Air brand color)
- Success: Green (#10b981)
- Error: Red (#ef4444)
- Background: Light gray (#f9fafb)

### Components
- **btn-primary**: Primary action buttons (red background)
- **btn-secondary**: Secondary buttons (gray background)
- **input-field**: Form inputs with focus states
- **card**: Content cards with shadow and padding

## 🔧 Configuration

### Vite (vite.config.js)
- Port: 3000
- Proxy: `/api` → `http://localhost:8080`
- Enables calling backend APIs from frontend

### Tailwind CSS
- Custom primary color palette
- Extended theme configuration
- PostCSS with Autoprefixer

## 📡 API Integration

All backend endpoints are integrated:

### Auth APIs
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login

### Item APIs
- `GET /api/items` - Get all items
- `GET /api/items/{id}` - Get item by ID
- `GET /api/items/category/{categoryId}` - Filter by category
- `GET /api/items/type/{type}` - Filter by VEG/NON_VEG
- `GET /api/items/search?query={query}` - Search items

### Category APIs
- `GET /api/categories` - Get all categories

### Cart APIs
- `GET /api/cart` - Get user's cart
- `POST /api/cart/add` - Add item to cart

### Order APIs
- `POST /api/orders/checkout` - Place order
- `GET /api/orders/my-orders` - Get user's orders
- `GET /api/orders/{id}` - Get order by ID

## 🔐 Authentication Flow

1. User registers → Auto-login → Redirect to Home
2. User logs in → Store JWT token → Redirect to Home
3. All API requests include `Authorization: Bearer {token}` header
4. 401 responses → Auto-redirect to Login
5. Logout → Clear token → Redirect to Login

## 📦 Dependencies Installed

```json
{
  "react": "^18.2.0",
  "react-dom": "^18.2.0",
  "react-router-dom": "^6.20.0",
  "axios": "^1.6.2",
  "react-hot-toast": "^2.4.1",
  "react-icons": "^4.12.0",
  "tailwindcss": "^3.3.6",
  "autoprefixer": "^10.4.16",
  "postcss": "^8.4.32"
}
```

## 🏃‍♂️ How to Run

### Step 1: Ensure Backend is Running
```bash
# Make sure Spring Boot backend is running on port 8080
# In your project root directory
mvn spring-boot:run
```

### Step 2: Install Dependencies (if not already done)
```bash
cd frontend
npm install
```

### Step 3: Start Frontend Development Server
```bash
npm run dev
```

The app will be available at: **http://localhost:3000**

## 🧪 Testing the Application

1. **Register a new user**
   - Go to http://localhost:3000
   - You'll be redirected to Login
   - Click "Sign up" → Fill registration form
   - You'll be auto-logged in and redirected to Home

2. **Browse Menu**
   - View all available items
   - Try filtering by VEG/NON_VEG
   - Try filtering by category
   - Try searching for items

3. **Add to Cart**
   - Click "Add" button on any item
   - See toast notification
   - Cart badge updates in header

4. **View Cart**
   - Click "Cart" in header
   - See all added items
   - View total amount

5. **Checkout**
   - Click "Proceed to Checkout"
   - Order is created
   - Redirected to Orders page

6. **View Orders**
   - See all your orders
   - Check order status
   - View order details

## 🔄 API Proxy

The Vite dev server proxies all `/api` requests to the backend:

```
Frontend Request: http://localhost:3000/api/items
↓
Proxied to: http://localhost:8080/api/items
```

This solves CORS issues during development.

## 🎯 Key Features

### Context API State Management
- **AuthContext**: Manages user authentication state globally
- **CartContext**: Manages cart state and operations

### Automatic JWT Injection
- Axios interceptor adds JWT token to all requests
- Automatic 401 handling with redirect to login

### Toast Notifications
- Success messages (green)
- Error messages (red)
- Auto-dismiss after 3-4 seconds

### Responsive Design
- Mobile-first approach
- Breakpoints: sm, md, lg
- Grid layouts adapt to screen size

## 🐛 Troubleshooting

### Backend Connection Issues
- Ensure backend is running on port 8080
- Check MySQL database is running
- Verify `application.properties` settings

### CORS Errors
- Vite proxy should handle this
- If issues persist, check backend CORS configuration

### Token Issues
- Clear localStorage and re-login
- Check JWT token in Application tab (DevTools)

### Items Not Loading
- Check if data.sql has been loaded into database
- Verify backend endpoints are working (use Postman)

## 📝 Notes

- All pages are protected except Login/Register
- Cart automatically refreshes on authentication
- Empty states are handled gracefully
- Loading states prevent duplicate actions
- Form validation with user-friendly error messages

## 🎨 UI Highlights

- **Modern Card Design**: Clean cards with subtle shadows
- **Color Coding**: VEG (green border), NON_VEG (red border)
- **Status Badges**: Color-coded order status
- **Animations**: Smooth transitions and loading spinners
- **Icons**: Intuitive icons from react-icons
- **Typography**: Clear hierarchy with Tailwind defaults

---

**Frontend Status**: ✅ **COMPLETE AND READY TO USE**

The frontend is fully integrated with your Spring Boot backend and ready for testing!
