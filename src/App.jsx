import React, { useState } from 'react';
import './App.css';

const sampleUsers = [
  { name: 'Alice Smith', email: 'alice@example.com' },
  { name: 'Bob Johnson', email: 'bob@example.com' },
  { name: 'Charlie Brown', email: 'charlie@example.com' },
  { name: 'Dana White', email: 'dana@example.com' },
  { name: 'Eve Black', email: 'eve@example.com' }
];

function App() {
  const [searchTerm, setSearchTerm] = useState('');
  const [filteredUsers, setFilteredUsers] = useState(sampleUsers);

  const handleSearch = (event) => {
    const term = event.target.value;
    setSearchTerm(term);
    if (term === '') {
      setFilteredUsers(sampleUsers);
    } else {
      const filtered = sampleUsers.filter(user =>
        user.name.toLowerCase().includes(term.toLowerCase())
      );
      setFilteredUsers(filtered);
    }
  };

  const handleClear = () => {
    setSearchTerm('');
    setFilteredUsers(sampleUsers);
  };

  return (
    <div className="App">
      <h1>User Search</h1>
      <input
        type="text"
        value={searchTerm}
        onChange={handleSearch}
        placeholder="Search users by name..."
      />
      <button onClick={handleClear}>Clear Search</button>
      <ul>
        {filteredUsers.length > 0 ? (
          filteredUsers.map((user, index) => (
            <li key={index}>{user.name} - {user.email}</li>
          ))
        ) : (
          <li>No users found.</li>
        )}
      </ul>
    </div>
  );
}

export default App;
