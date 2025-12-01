import { createSlice } from "@reduxjs/toolkit";

// Check for persisted user data
const persistedUser = localStorage.getItem("user");
let initialUser = null;
try {
  initialUser = persistedUser ? JSON.parse(persistedUser) : null;
} catch (error) {
  console.error("Error parsing persisted user data:", error);
  localStorage.removeItem("user"); // Clear corrupted data
}

const authSlice = createSlice({
  name: "auth",
  initialState: {
    isLoggedIn: !!initialUser,
    user: initialUser,
  },
  reducers: {
    login(state, action) {
      state.isLoggedIn = true;
      state.user = action.payload;
      localStorage.setItem("user", JSON.stringify(action.payload));
    },
    registerSuccess(state, action) {
      state.isLoggedIn = true;
      state.user = action.payload;
      localStorage.setItem("user", JSON.stringify(action.payload));
    },
    logout(state) {
      state.isLoggedIn = false;
      state.user = null;
      localStorage.removeItem("user");
    },
  },
});

export const { login, logout } = authSlice.actions;
export default authSlice.reducer;
