import React from 'react';

const ProductFilter = ({ category, setCategory }) => {
  return (
    <select value={category} onChange={e => setCategory(e.target.value)}>
      <option value="All Categories">All Categories</option>
      <option value="Electronics">Electronics</option>
      <option value="Books">Books</option>
      <option value="Clothing">Clothing</option>
      <option value="Furniture">Furniture</option>
    </select>
  );
};

export default ProductFilter;