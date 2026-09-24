import React, { useState } from 'react';
import './App.css';
import ProductList from './components/ProductList';
import ProductSearch from './components/ProductSearch';
import ProductFilter from './components/ProductFilter';
import ProductSummary from './components/ProductSummary';

function App() {
  const [searchQuery, setSearchQuery] = useState('');
  const [category, setCategory] = useState('All Categories');

  return (
    <div className="App">
      <h1>Product Management</h1>
      <ProductSearch searchQuery={searchQuery} setSearchQuery={setSearchQuery} />
      <ProductFilter category={category} setCategory={setCategory} />
      <ProductSummary filter={category} searchQuery={searchQuery} />
      <ProductList filter={category} searchQuery={searchQuery} />
    </div>
  );
}

export default App;