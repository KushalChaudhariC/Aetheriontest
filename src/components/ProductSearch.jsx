import React from 'react';

const ProductSearch = ({ searchQuery, setSearchQuery }) => {
  return (
    <input 
      type="text" 
      value={searchQuery} 
      onChange={e => setSearchQuery(e.target.value)} 
      placeholder="Search products by name..." 
    />
  );
};

export default ProductSearch;