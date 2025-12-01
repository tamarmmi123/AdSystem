import React, { useState, useEffect } from "react";
import UploadAdForm from "./UploadAdForm";
import "./AdGrid.css";
import { useSelector } from "react-redux";
import LoginForm from "../auth/LoginForm";
import RegisterForm from "../auth/RegisterForm";
import { useGetAdQuery } from "./apiSlice";

const AdGrid = () => {
  const isLoggedIn = useSelector((state) => {
    const authState = state.auth;
    const loggedIn = authState?.isLoggedIn || !!authState?.user;
    console.log("Auth state:", authState, "isLoggedIn:", loggedIn);
    return loggedIn;
  });

  const [showForm, setShowForm] = useState(false);
  const [selectedArea, setSelectedArea] = useState(null);
  const [showLoginModal, setShowLoginModal] = useState(false);
  const [showRegister, setShowRegister] = useState(false);

  // Fetch ads for all areas
  const { data: ad1 } = useGetAdQuery(1);
  const { data: ad2 } = useGetAdQuery(2);
  const { data: ad3 } = useGetAdQuery(3);
  const { data: ad4 } = useGetAdQuery(4);

  const adContent = [ad1, ad2, ad3, ad4];

  const handleAdvertiseClick = (area) => {
    console.log("handleAdvertiseClick called, isLoggedIn:", isLoggedIn);
    setSelectedArea(area);
    if (isLoggedIn) {
      setShowForm(true);
    } else {
      setShowRegister(false);
      setShowLoginModal(true);
    }
  };

  useEffect(() => {
    if (isLoggedIn && showLoginModal) {
      setShowLoginModal(false);
      setShowForm(true);
    }
  }, [isLoggedIn, showLoginModal]);

  const renderSlots = () => {
    return [0, 1, 2, 3].map((i) => {
      const ad = adContent?.[i] || null;
      return (
        <div key={i} className="ad-slot">
          {ad ? (
            <img src={ad.imageUrl} alt={`Ad ${i + 1}`} className="ad-image" />
          ) : (
            <button
              className="button"
              onClick={() => handleAdvertiseClick(i + 1)}
            >
              Advertise here
            </button>
          )}
        </div>
      );
    });
  };

  return (
    <div className="ad-grid-container">
      <div className="ad-grid">{renderSlots()}</div>

      {showForm && selectedArea && (
        <div className="form-container">
          <div>
            <button className="close-button" onClick={() => setShowForm(false)}>
              ×
            </button>
            <h2>Upload ad for slot {selectedArea}</h2>
            <UploadAdForm
              area={selectedArea}
              onUploadSuccess={() => {
                setShowForm(false);
              }}
            />
          </div>
        </div>
      )}

      {showLoginModal && (
        <div className="modal">
          <div>
            <button className="close-button" onClick={() => setShowLoginModal(false)}>
              ×
            </button>
            <h2>{showRegister ? "Register to advertise" : "Login to advertise"}</h2>

            {showRegister ? (
              <RegisterForm
                onSuccess={() => {
                  setShowLoginModal(false);
                  setShowForm(true);
                }}
                onCancel={() => setShowLoginModal(false)}
                onSwitchToLogin={() => setShowRegister(false)}
              />
            ) : (
              <LoginForm
                onSuccess={() => {
                  setShowLoginModal(false);
                  setShowForm(true);
                }}
                onCancel={() => setShowLoginModal(false)}
                onSwitchToRegister={() => setShowRegister(true)}
              />
            )}
          </div>
        </div>
      )}
    </div>
  );
};

export default AdGrid;
