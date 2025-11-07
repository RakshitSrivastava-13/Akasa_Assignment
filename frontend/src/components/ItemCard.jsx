import { Link } from 'react-router-dom';
import { useCart } from '../context/CartContext';
import { FiShoppingCart, FiPlus } from 'react-icons/fi';
import { useState } from 'react';

const ItemCard = ({ item }) => {
  const { addToCart } = useCart();
  const [adding, setAdding] = useState(false);

  const handleAddToCart = async () => {
    setAdding(true);
    await addToCart(item.id, 1);
    setAdding(false);
  };

  return (
    <div className="card overflow-hidden">
      <Link to={`/item/${item.id}`}>
        <div className="relative h-48 bg-gray-200 overflow-hidden">
          {item.imageUrl ? (
            <img
              src={item.imageUrl}
              alt={item.name}
              className="w-full h-full object-cover hover:scale-110 transition-transform duration-300"
            />
          ) : (
            <div className="w-full h-full flex items-center justify-center bg-gradient-to-br from-primary-100 to-primary-200">
              <span className="text-6xl">🍽️</span>
            </div>
          )}
          {!item.isAvailable && (
            <div className="absolute top-2 right-2 bg-red-500 text-white px-2 py-1 rounded text-xs font-semibold">
              Out of Stock
            </div>
          )}
        </div>
      </Link>
      <div className="p-4">
        <Link to={`/item/${item.id}`}>
          <h3 className="text-lg font-semibold text-gray-800 mb-1 hover:text-primary-600 transition-colors">
            {item.name}
          </h3>
        </Link>
        <p className="text-sm text-gray-600 mb-2 line-clamp-2">{item.description}</p>
        <div className="flex items-center justify-between mt-4">
          <div>
            <span className="text-xl font-bold text-primary-600">${item.price?.toFixed(2)}</span>
            {item.categoryName && (
              <span className="ml-2 text-xs text-gray-500 bg-gray-100 px-2 py-1 rounded">
                {item.categoryName}
              </span>
            )}
          </div>
          <button
            onClick={handleAddToCart}
            disabled={!item.isAvailable || adding}
            className={`flex items-center space-x-1 px-3 py-2 rounded-lg transition-colors ${
              item.isAvailable && !adding
                ? 'bg-primary-600 hover:bg-primary-700 text-white'
                : 'bg-gray-300 text-gray-500 cursor-not-allowed'
            }`}
          >
            {adding ? (
              <div className="animate-spin rounded-full h-4 w-4 border-b-2 border-white"></div>
            ) : (
              <FiPlus className="w-4 h-4" />
            )}
            <span className="text-sm font-medium">Add</span>
          </button>
        </div>
      </div>
    </div>
  );
};

export default ItemCard;

