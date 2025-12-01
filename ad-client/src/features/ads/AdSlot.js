import React, { useState } from "react";
import { useGetAdQuery } from "./apiSlice";

function AdSlot({ area, isLoggedIn, onAdvertiseClick }) {
  const { data: adName, isLoading } = useGetAdQuery(area);

  if (isLoading) return <div>Loading...</div>;

  return (
    <div
      style={{ border: "1px solid #ccc", padding: "10px", minHeight: "150px" }}
    >
      {adName ? (
        <img src={`/ads/${adName}.png`} alt="Ad" style={{ width: "100%" }} />
      ) : (
        <button onClick={() => onAdvertiseClick(area)}>
          {isLoggedIn ? "Upload your ad" : "Advertise here"}
        </button>
      )}
    </div>
  );
}

export default AdSlot;
