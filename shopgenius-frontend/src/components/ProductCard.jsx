import React from 'react';
import { Link } from 'react-router-dom';

const ProductCard = ({ product }) => {
  return (
    <Link to={`/product/${product.id}`} className="block">
      <div className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-xl transition-shadow duration-300 h-full flex flex-col">
        {/* Product Image Placeholder */}
        <div className="h-48 bg-gradient-to-br from-blue-400 to-purple-500 flex items-center justify-center">
          <span className="text-white text-6xl">📦</span>
        </div>
        
        {/* Product Info */}
        <div className="p-6 flex flex-col flex-grow">
          <h3 className="text-xl font-bold text-gray-800 mb-2">
            {product.name}
          </h3>
          
          <p className="text-gray-600 text-sm mb-4 line-clamp-2 flex-grow">
            {product.description || "No description available"}
          </p>
          
          <div className="flex items-center justify-between mt-auto">
            <span className="text-2xl font-bold text-green-600">
              ₹{product.price}
            </span>
            
            <span className="text-blue-600 font-semibold text-sm">
              View Details &rarr;
            </span>
          </div>
        </div>
      </div>
    </Link>
  );
};

export default ProductCard;