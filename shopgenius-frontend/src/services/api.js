import axios from 'axios';  // ✅ YEH LINE SABSE UPAR ADD KARO

const API_BASE_URL = 'http://localhost:8081';

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const getProducts = () => {
  return apiClient.get('/api/products');
};

export const getReviewsByProduct = (productId) => {
  return apiClient.get(`/api/reviews/product/${productId}`);
};

export const submitReview = (reviewData) => {
  return apiClient.post('/api/reviews', reviewData);
};

export default apiClient;