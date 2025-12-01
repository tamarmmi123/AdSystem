import { createApi, fetchBaseQuery } from "@reduxjs/toolkit/query/react";

export const adsApi = createApi({
  reducerPath: "adsApi",
  baseQuery: fetchBaseQuery({ baseUrl: "http://localhost:8080/api/" }),
  endpoints: (builder) => ({
    getAd: builder.query({
      query: (area) => `ad/${area}`,
      providesTags: ["Ad"],
    }),
    postAd: builder.mutation({
      query: (formData) => ({
        url: "ad",
        method: "POST",
        body: formData,
      }),
      invalidatesTags: ["Ad"],
    }),
    getPackages: builder.query({
      query: () => "packages",
    }),
  }),
  tagTypes: ["Ad"],
});

export const { useGetAdQuery, usePostAdMutation, useGetPackagesQuery } = adsApi;
