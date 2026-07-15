import React, { createContext, useState, useContext } from 'react';
import axios from 'axios';

const OrderContext = createContext();

export const useOrder = () => {
  const context = useContext(OrderContext);
  if (!context) {
    throw new Error('useOrder must be used within OrderProvider');
  }
  return context;
};

export const OrderProvider = ({ children }) => {
  const [orders, setOrders] = useState([]);
  const [currentOrder, setCurrentOrder] = useState(null);

  const placeOrder = async (orderData) => {
    try {
      const response = await axios.post('http://localhost:8082/api/orders', orderData);
      setCurrentOrder(response.data);
      setOrders((prev) => [...prev, response.data]);
      return { success: true, order: response.data };
    } catch (error) {
      console.error('Error placing order:', error);
      return { success: false, message: error.response?.data?.message || 'Order placement failed' };
    }
  };

  const fetchUserOrders = async (userId) => {
    try {
      const response = await axios.get(`http://localhost:8082/api/orders/user/${userId}`);
      setOrders(response.data);
      return { success: true, orders: response.data };
    } catch (error) {
      console.error('Error fetching orders:', error);
      return { success: false, message: 'Failed to fetch orders' };
    }
  };

  return (
    <OrderContext.Provider value={{ orders, currentOrder, placeOrder, fetchUserOrders }}>
      {children}
    </OrderContext.Provider>
  );
};