import React, { useState } from "react";
import { useDispatch } from "react-redux";

export default function LoginForm({ onSuccess, onCancel, onSwitchToRegister }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);
  const dispatch = useDispatch();

  const submit = async (e) => {
    e.preventDefault();
    setError(null);

    if (!email || !password) {
      setError("Email and password are required.");
      return;
    }

    setLoading(true);

    try {
      const body = new URLSearchParams();
      body.append("email", email);
      body.append("password", password);

      const res = await fetch("http://localhost:8080/api/login", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: body.toString(),
      });

      if (!res.ok) {
        const msg = await res.text();
        setError(msg || "Login failed. Try again.");
        setLoading(false);
        return;
      }

      const ok = await res.json();

      if (ok === true) {
        const user = { email };
        localStorage.setItem("user", JSON.stringify(user));
        dispatch({ type: "auth/login", payload: user });
        onSuccess && onSuccess(user);
      } else {
        setError("Incorrect email or password.");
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
        onChange={(e) => setEmail(e.target.value)}
        disabled={loading}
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
          {loading ? "Logging in..." : "Login"}
        </button>
      </div>

      <div className="mb-10">
        <span>Don't have an account? </span>
        <button
          type="button"
          className="switch-link"
          onClick={onSwitchToRegister}
          disabled={loading}
        >
          Register
        </button>
      </div>

      {error && <div className="auth-message error">{error}</div>}
    </form>
  );
}
