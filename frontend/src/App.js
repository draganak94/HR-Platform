import React, { useState, useEffect } from 'react';

const API = 'http://localhost:8080/api';

function App() {
  const [candidates, setCandidates] = useState([]);
  const [skills, setSkills] = useState([]);

  const [name, setName] = useState('');
  const [dob, setDob] = useState('');
  const [phone, setPhone] = useState('');
  const [email, setEmail] = useState('');

  const [newSkillName, setNewSkillName] = useState('');

  const [searchName, setSearchName] = useState('');
  const [searchSkill, setSearchSkill] = useState('');
  const [searchResults, setSearchResults] = useState([]);

  const [editId, setEditId] = useState('');
  const [editName, setEditName] = useState('');
  const [editDob, setEditDob] = useState('');
  const [editPhone, setEditPhone] = useState('');
  const [editEmail, setEditEmail] = useState('');

  const [addCandidateId, setAddCandidateId] = useState('');
  const [addSkillId, setAddSkillId] = useState('');
  const [addSkillError, setAddSkillError] = useState('');

  const [removeCandidateId, setRemoveCandidateId] = useState('');
  const [removeSkillId, setRemoveSkillId] = useState('');
  const [removeSkillError, setRemoveSkillError] = useState('');

  const [updateError, setUpdateError] = useState('');

  useEffect(() => {
    fetchCandidates();
    fetchSkills();
  }, []);

  function fetchCandidates() {
    fetch(`${API}/candidates`)
      .then(res => res.json())
      .then(data => setCandidates(data))
      .catch(err => console.log(err));
  }

  function fetchSkills() {
    fetch(`${API}/skills`)
      .then(res => res.json())
      .then(data => setSkills(data))
      .catch(err => console.log(err));
  }

  function addCandidate(e) {
    e.preventDefault();
    const body = { name, dateOfBirth: dob, contactNumber: phone, email };
    fetch(`${API}/candidates`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(body)
    })
      .then(res => res.json())
      .then(() => {
        fetchCandidates();
        setName(''); setDob(''); setPhone(''); setEmail('');
      });
  }

  function deleteCandidate(id) {
    fetch(`${API}/candidates/${id}`, { method: 'DELETE' })
      .then(() => fetchCandidates());
  }

  function addSkill(e) {
    e.preventDefault();
    fetch(`${API}/skills`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ name: newSkillName })
    })
      .then(res => res.json())
      .then(() => {
        fetchSkills();
        setNewSkillName('');
      });
  }

  function deleteSkill(id) {
    fetch(`${API}/skills/${id}`, { method: 'DELETE' })
      .then(() => fetchSkills());
  }

  function updateCandidate(e) {
    e.preventDefault();
    setUpdateError('');
    const body = { name: editName, dateOfBirth: editDob, contactNumber: editPhone, email: editEmail };
    fetch(`${API}/candidates/${editId}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(body)
    })
      .then(res => {
        if (res.status === 404) {
          setUpdateError('ID is not valid');
          return null;
        }
        return res.json();
      })
      .then(data => {
        if (data) {
          fetchCandidates();
          setEditId(''); setEditName(''); setEditDob(''); setEditPhone(''); setEditEmail('');
        }
      });
  }

  function addSkillToCandidate(e) {
    e.preventDefault();
    setAddSkillError('');
    fetch(`${API}/candidates/${addCandidateId}/skills/${addSkillId}`, { method: 'POST' })
      .then(res => {
        if (res.status === 404) {
          setAddSkillError('ID is not valid');
          return null;
        }
        return res.json();
      })
      .then(data => {
        if (data) {
          fetchCandidates();
          setAddCandidateId(''); setAddSkillId('');
        }
      });
  }

  function removeSkillFromCandidate(e) {
    e.preventDefault();
    setRemoveSkillError('');
    fetch(`${API}/candidates/${removeCandidateId}/skills/${removeSkillId}`, { method: 'DELETE' })
      .then(res => {
        if (res.status === 404) {
          setRemoveSkillError('ID is not valid');
          return null;
        }
        return res.json();
      })
      .then(data => {
        if (data) {
          fetchCandidates();
          setRemoveCandidateId(''); setRemoveSkillId('');
        }
      });
  }

  function searchByName(e) {
    e.preventDefault();
    fetch(`${API}/candidates/search?name=${searchName}`)
      .then(res => res.json())
      .then(data => setSearchResults(data));
  }

  function searchBySkill(e) {
    e.preventDefault();
    fetch(`${API}/candidates/by-skill?skills=${searchSkill}`)
      .then(res => res.json())
      .then(data => setSearchResults(data));
  }

  return (
    <div>
      <h1>HR Platform</h1>
      <hr />

      <h2>Add Candidate</h2>
      <form onSubmit={addCandidate}>
        <div>
          Name: <input value={name} onChange={e => setName(e.target.value)} required />
        </div>
        <div>
          Date of birth: <input type="date" value={dob} onChange={e => setDob(e.target.value)} />
        </div>
        <div>
          Phone: <input value={phone} onChange={e => setPhone(e.target.value)} />
        </div>
        <div>
          Email: <input type="email" value={email} onChange={e => setEmail(e.target.value)} />
        </div>
        <button type="submit">Add</button>
      </form>

      <hr />

      <h2>All Candidates</h2>
      {candidates.length === 0 && <p>No candidates found.</p>}
      <table border="1">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Date of birth</th>
            <th>Phone</th>
            <th>Email</th>
            <th>Skills</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          {candidates.map(c => (
            <tr key={c.id}>
              <td>{c.id}</td>
              <td>{c.name}</td>
              <td>{c.dateOfBirth}</td>
              <td>{c.contactNumber}</td>
              <td>{c.email}</td>
              <td>{c.skills.map(s => s.name).join(', ')}</td>
              <td>
                <button onClick={() => deleteCandidate(c.id)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      <hr />

      <h2>Update Candidate</h2>
      <form onSubmit={updateCandidate}>
        <div>
          Candidate ID: <input value={editId} onChange={e => setEditId(e.target.value)} required />
        </div>
        <div>
          New name: <input value={editName} onChange={e => setEditName(e.target.value)} />
        </div>
        <div>
          New date of birth: <input type="date" value={editDob} onChange={e => setEditDob(e.target.value)} />
        </div>
        <div>
          New phone: <input value={editPhone} onChange={e => setEditPhone(e.target.value)} />
        </div>
        <div>
          New email: <input value={editEmail} onChange={e => setEditEmail(e.target.value)} />
        </div>
        <button type="submit">Update</button>
        {updateError && <p style={{color: 'red'}}>{updateError}</p>}
      </form>

      <hr />

      <h2>Skills</h2>
      <form onSubmit={addSkill}>
        Skill name: <input value={newSkillName} onChange={e => setNewSkillName(e.target.value)} required />
        <button type="submit">Add skill</button>
      </form>
      <ul>
        {skills.map(s => (
          <li key={s.id}>
            [{s.id}] {s.name} <button onClick={() => deleteSkill(s.id)}>Delete</button>
          </li>
        ))}
      </ul>

      <hr />

      <h2>Add Skill to Candidate</h2>
      <form onSubmit={addSkillToCandidate}>
        <div>
          Candidate ID: <input value={addCandidateId} onChange={e => setAddCandidateId(e.target.value)} required />
        </div>
        <div>
          Skill ID: <input value={addSkillId} onChange={e => setAddSkillId(e.target.value)} required />
        </div>
        <button type="submit">Add</button>
        {addSkillError && <p style={{color: 'red'}}>{addSkillError}</p>}
      </form>

      <hr />

      <h2>Remove Skill from Candidate</h2>
      <form onSubmit={removeSkillFromCandidate}>
        <div>
          Candidate ID: <input value={removeCandidateId} onChange={e => setRemoveCandidateId(e.target.value)} required />
        </div>
        <div>
          Skill ID: <input value={removeSkillId} onChange={e => setRemoveSkillId(e.target.value)} required />
        </div>
        <button type="submit">Remove</button>
        {removeSkillError && <p style={{color: 'red'}}>{removeSkillError}</p>}
      </form>

      <hr />

      <h2>Search</h2>
      <form onSubmit={searchByName}>
        Search by name: <input value={searchName} onChange={e => setSearchName(e.target.value)} />
        <button type="submit">Search</button>
      </form>
      <br />
      <form onSubmit={searchBySkill}>
        Search by skill: <input value={searchSkill} onChange={e => setSearchSkill(e.target.value)} />
        <button type="submit">Search</button>
      </form>

      {searchResults.length > 0 && (
        <div>
          <h3>Search results:</h3>
          <table border="1">
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Skills</th>
              </tr>
            </thead>
            <tbody>
              {searchResults.map(c => (
                <tr key={c.id}>
                  <td>{c.id}</td>
                  <td>{c.name}</td>
                  <td>{c.email}</td>
                  <td>{c.skills.map(s => s.name).join(', ')}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}

export default App;
