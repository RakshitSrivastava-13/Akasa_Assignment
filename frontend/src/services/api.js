import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add token to requests
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Handle response errors
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

// Auth API
export const authAPI = {
  register: (data) => api.post('/auth/register', data),
  login: (data) => api.post('/auth/login', data),
};

// Items API
export const itemsAPI = {
  getAll: () => api.get('/items'),
  getById: (id) => api.get(`/items/${id}`),
  getByCategory: (categoryId) => api.get(`/items/category/${categoryId}`),
  getByType: (type) => api.get(`/items/type/${type}`),
  search: (query) => api.get(`/items/search?query=${query}`),
};

// Categories API
export const categoriesAPI = {
  getAll: () => api.get('/categories'),
};

// Cart API
export const cartAPI = {
  add: (data) => api.post('/cart/add', data),
  get: (sessionId) => api.get(`/cart${sessionId ? `?sessionId=${sessionId}` : ''}`),
  updateQuantity: (cartItemId, quantity) => api.put(`/cart/item/${cartItemId}?quantity=${quantity}`),
  remove: (cartItemId) => api.delete(`/cart/item/${cartItemId}`),
  clear: (sessionId) => api.delete(`/cart/clear${sessionId ? `?sessionId=${sessionId}` : ''}`),
};

// Orders API
export const ordersAPI = {
  checkout: (sessionId) => api.post(`/orders/checkout${sessionId ? `?sessionId=${sessionId}` : ''}`),
  getHistory: () => api.get('/orders/history'),
  getById: (orderId) => api.get(`/orders/${orderId}`),
  getByOrderNumber: (orderNumber) => api.get(`/orders/number/${orderNumber}`),
};

export default api;

