import React, { useState } from "react";
import { useDispatch } from "react-redux";

export default function RegisterForm({ onSuccess, onCancel, onSwitchToLogin }) {
  const [email, setEmail] = useState("");
  const [name, setName] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);
  const dispatch = useDispatch();

  const submit = async (e) => {
    e.preventDefault();
    setError(null);

    if (!email || !name || !password) {
      setError("All fields are required.");
      return;
    }

    if (!email.includes("@")) {
      setError("Please enter a valid email.");
      return;
    }

    setLoading(true);

    try {
      const body = new URLSearchParams();
      body.append("email", email);
      body.append("name", name);
      body.append("password", password);

      const res = await fetch("http://localhost:8080/api/register", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: body.toString(),
      });

      if (!res.ok) {
        const msg = await res.text();
        setError(msg || "Registration failed.");
        setLoading(false);
        return;
      }

      const ok = await res.json();

      if (ok === true) {
        const user = { email, name };
        localStorage.setItem("user", JSON.stringify(user));
        dispatch({ type: "auth/registerSuccess", payload: user });
        onSuccess && onSuccess(user);
      } else {
        setError("This email is already registered.");
      }
    } catch (err) {
      console.error(err);
      setError("Network error. Please try again.");
    }

    setLoading(false);
  };

  return (
    <form onSubmit={submit} className="auth-form">
      <input
        type="email"
        placeholder="Email"
        value={email}
        disabled={loading}
        onChange={(e) => setEmail(e.target.value)}
        required
      />

      <input
        type="text"
        placeholder="Name"
        value={name}
        disabled={loading}
        onChange={(e) => setName(e.target.value)}
        required
      />

      <input
        type="password"
        placeholder="Password"
        value={password}
        disabled={loading}
        onChange={(e) => setPassword(e.target.value)}
        required
      />

      <div className="button-group">
        <button type="submit" className="button" disabled={loading}>
          {loading ? "Registering..." : "Register"}
        </button>
      </div>

      <div className="mb-10">
        <span>Already have an account? </span>
        <button
          type="button"
          className="switch-link"
          onClick={onSwitchToLogin}
          disabled={loading}
        >
          Login
        </button>
      </div>

      {error && <div className="auth-message error">{error}</div>}
    </form>
  );
}
