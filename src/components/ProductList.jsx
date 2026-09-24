import React, { useState } from 'react';
import { products } from '../data/products';

const ProductList = ({ filter, searchQuery }) => {
  const filteredProducts = products.filter(product => 
    (filter === 'All Categories' || product.category === filter) &&
    product.name.toLowerCase().includes(searchQuery.toLowerCase())
  );

  return (
    <div>
      {filteredProducts.length > 0 ? (
        <ul>
          {filteredProducts.map(product => (
            <li key={product.id}>
              {product.name} - ${product.price} - {product.category} - 
              {product.stock > 0 ? 'In Stock' : 'Out of Stock'}
            </li>
          ))}
        </ul>
      ) : (
        <p>No products found</p>
      )}
    </div>
  );
};

export default ProductList;