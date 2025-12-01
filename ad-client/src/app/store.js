import { configureStore } from "@reduxjs/toolkit";
import { adsApi } from "../features/ads/apiSlice";
import authReducer from "../features/auth/authSlice";

export const store = configureStore({
  reducer: {
    [adsApi.reducerPath]: adsApi.reducer,
    auth: authReducer,
  },
  middleware: (getDefaultMiddleware) =>
    getDefaultMiddleware().concat(adsApi.middleware),
});

export default store;
