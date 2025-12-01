import React, { useEffect, useState } from "react";

const AdDisplay = ({ area }) => {
  const [ad, setAd] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetch(`http://localhost:8080/api/ad/${area}`)
      .then(res => res.json())
      .then(data => {
        setAd(data);
        setLoading(false);
      })
      .catch(err => console.error(err));
  }, [area]);

  if (loading) return <p>Loading...</p>;
  if (!ad) return <p>No ad found.</p>;

  return (
    <div>
      <img 
        src={`http://localhost:8080${ad.imageUrl}`}
        alt="Ad"
        style={{ maxWidth: "100%", height: "auto" }}
      />
    </div>
  );
};

export default AdDisplay;