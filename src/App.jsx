import React, { useState } from 'react';
import './App.css';

function App() {
  const [tasks, setTasks] = useState([
    { id: 1, text: 'Sample Task 1', completed: false },
    { id: 2, text: 'Sample Task 2', completed: false },
    { id: 3, text: 'Sample Task 3', completed: false }
  ]);

  const completeTask = (id) => {
    setTasks(tasks.map(task =>
      task.id === id ? { ...task, completed: !task.completed } : task
    ));
  };

  const resetTasks = () => {
    setTasks(tasks.map(task => ({ ...task, completed: false })));
  };

  const completedCount = tasks.filter(task => task.completed).length;

  return (
    <div className="App">
      <h2>Task List</h2>
      <p>Total Tasks: {tasks.length}</p>
      <p>Completed Tasks: {completedCount}</p>
      <button onClick={resetTasks}>Reset Tasks</button>
      <ul>
        {tasks.map(task => (
          <li key={task.id} style={{ textDecoration: task.completed ? 'line-through' : 'none' }}>
            {task.text}
            <button onClick={() => completeTask(task.id)}>
              {task.completed ? 'Undo' : 'Complete'}
            </button>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default App;
