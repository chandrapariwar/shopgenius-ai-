import React, { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import { getReviewsByProduct, submitReview } from '../services/api';
import Toast from '../components/Toast';
import LoadingSpinner from '../components/LoadingSpinner';
import { useCart } from '../context/CartContext'; // ✅ 1. Cart Context Import kiya

const ProductDetail = () => {
  const { id } = useParams();
  const [reviews, setReviews] = useState([]);
  const [loading, setLoading] = useState(true);
  const [newReview, setNewReview] = useState({ rating: 5, comment: '' });
  const [submitting, setSubmitting] = useState(false);
  const [toast, setToast] = useState(null);
  
  const { addToCart } = useCart(); // ✅ 2. useCart hook use kiya

  // Mock product data
  const product = {
    id: 1,
    name: 'MacBook Pro M3',
    price: 2500,
    description: 'Apple Laptop for developers',
    category: 'Electronics'
  };

  useEffect(() => {
    const fetchReviews = async () => {
      try {
        const response = await getReviewsByProduct(id);
        setReviews(response.data);
        setLoading(false);
      } catch (error) {
        console.error('Error fetching reviews:', error);
        setLoading(false);
      }
    };

    fetchReviews();
  }, [id]);

  // ✅ 3. Add to Cart Function banaya
  const handleAddToCart = () => {
    console.log('🛒 Add to Cart clicked! Product:', product);
    addToCart(product, 1);
    setToast({ message: `${product.name} added to cart!`, type: 'success' });
  };

  const handleSubmitReview = async (e) => {
    e.preventDefault();
    setSubmitting(true);
    
    try {
      const reviewData = {
        productId: parseInt(id),
        userId: 1,
        rating: parseInt(newReview.rating),
        comment: newReview.comment
      };
      
      await submitReview(reviewData);
      setToast({ message: 'Review submitted successfully! AI is processing it...', type: 'success' });
      setNewReview({ rating: 5, comment: '' });
      
      const response = await getReviewsByProduct(id);
      setReviews(response.data);
    } catch (error) {
      console.error('Error submitting review:', error);
      setToast({ message: 'Failed to submit review', type: 'error' });
    } finally {
      setSubmitting(false);
    }
  };

  const renderStars = (rating) => {
    const stars = [];
    for (let i = 1; i <= 5; i++) {
      if (i <= rating) {
        stars.push(<span key={i} className="text-yellow-400 text-xl">★</span>);
      } else {
        stars.push(<span key={i} className="text-gray-300 text-xl">★</span>);
      }
    }
    return stars;
  };

  return (
    <div className="container mx-auto px-4 py-8 max-w-6xl">
      {toast && (
        <Toast 
          message={toast.message} 
          type={toast.type} 
          onClose={() => setToast(null)} 
        />
      )}

      {/* Product Info Section */}
      <div className="bg-white rounded-lg shadow-lg p-8 mb-8">
        <div className="grid md:grid-cols-2 gap-8">
          <div className="h-80 bg-gradient-to-br from-blue-400 to-purple-500 rounded-lg flex items-center justify-center">
            <span className="text-8xl">📦</span>
          </div>
          
          <div>
            <h1 className="text-4xl font-bold text-gray-800 mb-4">
              {product.name}
            </h1>
            <p className="text-gray-600 mb-4">{product.description}</p>
            <p className="text-sm text-gray-500 mb-6">Category: {product.category}</p>
            
            <div className="flex items-center justify-between mb-6">
              <span className="text-4xl font-bold text-green-600">
                ₹{product.price}
              </span>
              
              {/* ✅ 4. Button mein onClick add kiya */}
              <button 
                onClick={handleAddToCart}
                className="bg-blue-600 hover:bg-blue-700 text-white px-8 py-3 rounded-lg font-semibold transition-colors shadow-md hover:shadow-lg"
              >
                🛒 Add to Cart
              </button>
            </div>
          </div>
        </div>
      </div>

      {/* AI Summary Box */}
      <div className="bg-gradient-to-r from-purple-500 to-pink-500 rounded-lg shadow-lg p-6 mb-8 text-white">
        <h2 className="text-2xl font-bold mb-3 flex items-center gap-2">
          🤖 AI Summary
        </h2>
        <p className="text-lg">
          {reviews.length > 0 
            ? "Customers love this product! Highly rated for quality and performance." 
            : "No reviews yet. Be the first to review!"}
        </p>
      </div>

      {/* Reviews Section */}
      <div className="bg-white rounded-lg shadow-lg p-8 mb-8">
        <h2 className="text-3xl font-bold text-gray-800 mb-6 flex items-center gap-3">
          💬 Customer Reviews ({reviews.length})
        </h2>

        {loading ? (
          <LoadingSpinner />
        ) : reviews.length === 0 ? (
          <p className="text-center text-gray-600 py-8">
            No reviews yet. Be the first to review this product!
          </p>
        ) : (
          <div className="space-y-4">
            {reviews.map((review) => (
              <div key={review.id} className="border-b border-gray-200 pb-4">
                <div className="flex items-center justify-between mb-2">
                  <div className="flex items-center gap-2">
                    <div className="flex">{renderStars(review.rating)}</div>
                    <span className="font-semibold text-gray-700">
                      User #{review.userId}
                    </span>
                  </div>
                  <span className="text-sm text-gray-500">
                    {review.reviewDate 
                      ? new Date(review.reviewDate).toLocaleDateString('en-US', {
                          year: 'numeric',
                          month: 'long',
                          day: 'numeric'
                        })
                      : 'Recently'}
                  </span>
                </div>
                <p className="text-gray-700">{review.comment}</p>
              </div>
            ))}
          </div>
        )}
      </div>

      {/* Review Form */}
      <div className="bg-white rounded-lg shadow-lg p-8">
        <h2 className="text-2xl font-bold text-gray-800 mb-6">
          ✍️ Write a Review
        </h2>
        
        <form onSubmit={handleSubmitReview} className="space-y-4">
          <div>
            <label className="block text-gray-700 font-semibold mb-2">
              Rating
            </label>
            <select
              value={newReview.rating}
              onChange={(e) => setNewReview({...newReview, rating: e.target.value})}
              className="w-full border border-gray-300 rounded-lg px-4 py-2 focus:outline-none focus:ring-2 focus:ring-blue-500"
            >
              {[5, 4, 3, 2, 1].map((num) => (
                <option key={num} value={num}>
                  {num} Star{num > 1 ? 's' : ''}
                </option>
              ))}
            </select>
          </div>

          <div>
            <label className="block text-gray-700 font-semibold mb-2">
              Your Review
            </label>
            <textarea
              value={newReview.comment}
              onChange={(e) => setNewReview({...newReview, comment: e.target.value})}
              required
              rows="4"
              className="w-full border border-gray-300 rounded-lg px-4 py-2 focus:outline-none focus:ring-2 focus:ring-blue-500"
              placeholder="Share your experience with this product..."
            />
          </div>

          <button
            type="submit"
            disabled={submitting}
            className="bg-green-600 hover:bg-green-700 text-white px-6 py-3 rounded-lg font-semibold transition-colors disabled:bg-gray-400"
          >
            {submitting ? 'Submitting...' : 'Submit Review'}
          </button>
        </form>
      </div>
    </div>
  );
};

export default ProductDetail;