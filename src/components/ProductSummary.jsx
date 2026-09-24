import React from 'react';
import { products } from '../data/products';

const ProductSummary = ({ filter, searchQuery }) => {
  const filteredProducts = products.filter(product => 
    (filter === 'All Categories' || product.category === filter) &&
    product.name.toLowerCase().includes(searchQuery.toLowerCase())
  );
  const inStock = filteredProducts.filter(product => product.stock > 0).length;
  const outOfStock = filteredProducts.length - inStock;

  return (
    <div>
      <p>Total Products: {filteredProducts.length}</p>
      <p>In Stock: {inStock}</p>
      <p>Out of Stock: {outOfStock}</p>
    </div>
  );
};

export default ProductSummary;