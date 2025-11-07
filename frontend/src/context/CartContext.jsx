import { createContext, useContext, useState, useEffect } from 'react';
import { cartAPI } from '../services/api';
import { toast } from 'react-toastify';
import { useAuth } from './AuthContext';

const CartContext = createContext();

export const useCart = () => {
  const context = useContext(CartContext);
  if (!context) {
    throw new Error('useCart must be used within a CartProvider');
  }
  return context;
};

export const CartProvider = ({ children }) => {
  const [cart, setCart] = useState(null);
  const [loading, setLoading] = useState(false);
  const { isAuthenticated } = useAuth();

  const getSessionId = () => {
    let sessionId = localStorage.getItem('sessionId');
    if (!sessionId) {
      sessionId = `session_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`;
      localStorage.setItem('sessionId', sessionId);
    }
    return sessionId;
  };

  const fetchCart = async () => {
    if (!isAuthenticated) {
      const sessionId = getSessionId();
      try {
        setLoading(true);
        const response = await cartAPI.get(sessionId);
        setCart(response.data.data);
      } catch (error) {
        // Cart might not exist yet
        setCart({ items: [], totalAmount: 0, totalItems: 0 });
      } finally {
        setLoading(false);
      }
      return;
    }

    try {
      setLoading(true);
      const response = await cartAPI.get();
      setCart(response.data.data);
    } catch (error) {
      setCart({ items: [], totalAmount: 0, totalItems: 0 });
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchCart();
  }, [isAuthenticated]);

  const addToCart = async (itemId, quantity = 1) => {
    try {
      const response = await cartAPI.add({ itemId, quantity });
      setCart(response.data.data);
      toast.success('Item added to cart!');
      return { success: true };
    } catch (error) {
      const message = error.response?.data?.message || 'Failed to add item to cart';
      toast.error(message);
      return { success: false, error: message };
    }
  };

  const updateQuantity = async (cartItemId, quantity) => {
    try {
      const response = await cartAPI.updateQuantity(cartItemId, quantity);
      setCart(response.data.data);
      toast.success('Cart updated!');
    } catch (error) {
      const message = error.response?.data?.message || 'Failed to update cart';
      toast.error(message);
    }
  };

  const removeFromCart = async (cartItemId) => {
    try {
      await cartAPI.remove(cartItemId);
      await fetchCart();
      toast.success('Item removed from cart!');
    } catch (error) {
      const message = error.response?.data?.message || 'Failed to remove item';
      toast.error(message);
    }
  };

  const clearCart = async () => {
    try {
      const sessionId = isAuthenticated ? null : getSessionId();
      await cartAPI.clear(sessionId);
      setCart({ items: [], totalAmount: 0, totalItems: 0 });
      toast.success('Cart cleared!');
    } catch (error) {
      const message = error.response?.data?.message || 'Failed to clear cart';
      toast.error(message);
    }
  };

  const value = {
    cart,
    loading,
    addToCart,
    updateQuantity,
    removeFromCart,
    clearCart,
    refreshCart: fetchCart,
    itemCount: cart?.totalItems || 0,
  };

  return <CartContext.Provider value={value}>{children}</CartContext.Provider>;
};

