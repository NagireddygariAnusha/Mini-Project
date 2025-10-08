import React, { useState, useEffect } from 'react';
import './App.css';

function App() {
  // Load initial tasks from localStorage if present
  const [tasks, setTasks] = useState(() => {
    try {
      const raw = localStorage.getItem('tasks');
      return raw ? JSON.parse(raw) : [];
    } catch (e) {
      console.warn('Failed to parse tasks from localStorage:', e);
      return [];
    }
  });

  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');

  // Editing state
  const [editIndex, setEditIndex] = useState(-1);
  const [editTitle, setEditTitle] = useState('');
  const [editDescription, setEditDescription] = useState('');

  // Persist tasks to localStorage whenever they change
  useEffect(() => {
    try {
      localStorage.setItem('tasks', JSON.stringify(tasks));
    } catch (e) {
      console.warn('Failed to save tasks to localStorage:', e);
    }
  }, [tasks]);

  const handleAddTask = (e) => {
    e.preventDefault();
    if (!title.trim() || !description.trim()) return;
    setTasks((prev) => [...prev, { title: title.trim(), description: description.trim() }]);
    setTitle('');
    setDescription('');
  };

  const handleDeleteTask = (index) => {
    // If deleting the item currently being edited, cancel edit
    setTasks((prev) => prev.filter((_, i) => i !== index));
    if (editIndex === index) {
      setEditIndex(-1);
      setEditTitle('');
      setEditDescription('');
    }
  };

  const startEdit = (index) => {
    const t = tasks[index];
    setEditIndex(index);
    setEditTitle(t.title);
    setEditDescription(t.description);
  };

  const cancelEdit = () => {
    setEditIndex(-1);
    setEditTitle('');
    setEditDescription('');
  };

  const saveEdit = (index) => {
    if (!editTitle.trim() || !editDescription.trim()) return;
    setTasks((prev) => prev.map((task, i) => (i === index ? { title: editTitle.trim(), description: editDescription.trim() } : task)));
    cancelEdit();
  };

  return (
    <div className="container">
      <h1>Task Manager App</h1>

      <form onSubmit={handleAddTask} className="task-form">
        <input
          type="text"
          placeholder="Task Title"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
        />
        <input
          type="text"
          placeholder="Task Description"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          required
        />
        <button type="submit">Add Task</button>
      </form>

      <ul className="task-list">
        {tasks.map((task, idx) => (
          <li key={idx} className="task-item">
            {editIndex === idx ? (
              <div className="edit-row">
                <input value={editTitle} onChange={(e) => setEditTitle(e.target.value)} />
                <input value={editDescription} onChange={(e) => setEditDescription(e.target.value)} />
                <button onClick={() => saveEdit(idx)}>Save</button>
                <button onClick={cancelEdit}>Cancel</button>
              </div>
            ) : (
              <>
                <div>
                  <strong>{task.title}</strong>: {task.description}
                </div>
                <div className="task-actions">
                  <button onClick={() => startEdit(idx)} className="edit-btn">Edit</button>
                  <button onClick={() => handleDeleteTask(idx)} className="delete-btn">Delete</button>
                </div>
              </>
            )}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default App;
