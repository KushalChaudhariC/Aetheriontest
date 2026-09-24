import React, { useState } from 'react';
import ProfileCard from './ProfileCard';
import userData from '../data/userData';

const UserProfile = () => {
  const [name, setName] = useState(userData.name);
  const [isEditing, setIsEditing] = useState(false);

  const handleEditClick = () => {
    setIsEditing(true);
  };

  const handleSaveClick = () => {
    setIsEditing(false);
    userData.name = name;
  };

  return (
    <div>
      <ProfileCard name={name} email={userData.email} role={userData.role} />
      {isEditing ? (
        <div>
          <input type="text" value={name} onChange={(e) => setName(e.target.value)} />
          <button onClick={handleSaveClick}>Save</button>
        </div>
      ) : (
        <button onClick={handleEditClick}>Edit Profile</button>
      )}
    </div>
  );
};

export default UserProfile;