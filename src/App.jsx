import React from 'react';
import './App.css';
import { useTtlCache } from './hooks/useTtlCache';

function App() {
  const fetchProducts = () => fetch('/api/products').then(res => res.json());
  const products = useTtlCache('products', fetchProducts);

  return (
    <div className="App">
      <header className="App-header">
        <h1>Product List</h1>
        {products ? (
          <ul>
            {products.map(product => (
              <li key={product.id}>{product.name}</li>
            ))}
          </ul>
        ) : (
          <p>Loading...</p>
        )}
      </header>
    </div>
  );
}

export default App;
