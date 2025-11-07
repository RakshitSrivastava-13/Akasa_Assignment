# Akasa Food Ordering - Frontend

A modern, professional React.js frontend application for the Akasa Food Ordering system, built with Tailwind CSS.

## Features

- 🎨 Modern, responsive UI with Tailwind CSS
- 🔐 User authentication (Login/Signup)
- 🛒 Shopping cart functionality
- 📱 Mobile-friendly design
- 🍽️ Browse menu items by category
- 🔍 Search functionality
- 📦 Order history
- ⚡ Fast and optimized with Vite

## Prerequisites

- Node.js (v16 or higher)
- npm or yarn
- Backend API running on `http://localhost:8080`

## Installation

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

## Running the Application

Start the development server:
```bash
npm run dev
```

The application will be available at `http://localhost:3000`

## Building for Production

To create a production build:
```bash
npm run build
```

The built files will be in the `dist` directory.

## Project Structure

```
frontend/
├── src/
│   ├── components/      # Reusable UI components
│   │   ├── Navbar.jsx
│   │   ├── Footer.jsx
│   │   ├── ItemCard.jsx
│   │   ├── ProtectedRoute.jsx
│   │   └── PublicRoute.jsx
│   ├── context/         # React Context providers
│   │   ├── AuthContext.jsx
│   │   └── CartContext.jsx
│   ├── pages/           # Page components
│   │   ├── Home.jsx
│   │   ├── Menu.jsx
│   │   ├── Login.jsx
│   │   ├── Signup.jsx
│   │   ├── ItemDetail.jsx
│   │   ├── Cart.jsx
│   │   └── Orders.jsx
│   ├── services/        # API service layer
│   │   └── api.js
│   ├── App.jsx          # Main app component
│   ├── main.jsx         # Entry point
│   └── index.css        # Global styles
├── index.html
├── package.json
├── vite.config.js
└── tailwind.config.js
```

## Technologies Used

- **React 18** - UI library
- **React Router** - Routing
- **Tailwind CSS** - Styling
- **Axios** - HTTP client
- **React Toastify** - Notifications
- **React Icons** - Icon library
- **Vite** - Build tool

## API Integration

The frontend communicates with the backend API at `http://localhost:8080/api`. Make sure the backend is running before starting the frontend.

## Features Overview

### Authentication
- User registration and login
- JWT token-based authentication
- Protected routes for authenticated users

### Shopping Cart
- Add items to cart
- Update quantities
- Remove items
- View cart total
- Session-based cart for guests

### Menu Browsing
- View all items
- Filter by category
- Search items
- View item details

### Orders
- Place orders from cart
- View order history
- Order details and status

## Development

The app uses Vite for fast development with hot module replacement. Any changes you make will be reflected immediately in the browser.

## License

This project is part of the Akasa Food Ordering system.

