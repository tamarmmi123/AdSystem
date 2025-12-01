import React, { useState } from "react";
import "./UploadAdForm.css";
import { usePostAdMutation } from "./apiSlice";
import { useSelector } from "react-redux";

const UploadAdForm = (props) => {
  const [file, setFile] = useState(null);
  const [maxDisplays, setMaxDisplays] = useState(100);
  const [maxDays, setMaxDays] = useState(7);
  const [postAd, { isLoading, error, isSuccess }] = usePostAdMutation();
  const user = useSelector((state) => state.auth?.user);

  const handleSubmit = async (e) => {
    e.preventDefault();

    const fd = new FormData();
    fd.append("file", file);
    fd.append("area", String(props.area));
    if (user?.email) {
      fd.append("email", user.email);
    }
    fd.append("maxDisplays", String(maxDisplays));
    fd.append("maxDays", String(maxDays));

    try {
      console.log("Starting ad upload...");
      await postAd(fd).unwrap();
      console.log("Ad upload successful");
      props.onUploadSuccess && props.onUploadSuccess();
    } catch (err) {
      console.error("Upload failed:", err);
    }
  };

  return (
    <form className="upload-form" onSubmit={handleSubmit}>
      <div>
        <label>Image:</label>
        <input
          type="file"
          accept="image/*"
          onChange={(e) => setFile(e.target.files[0])}
          className="file-input"
          required
        />
      </div>

      <div>
        <label>Maximum Displays:</label>
        <input
          type="number"
          min="1"
          value={maxDisplays}
          onChange={(e) => setMaxDisplays(parseInt(e.target.value) || 1)}
          required
        />
      </div>

      <div>
        <label>Maximum Days:</label>
        <input
          type="number"
          min="1"
          value={maxDays}
          onChange={(e) => setMaxDays(parseInt(e.target.value) || 1)}
          required
        />
      </div>

      <button type="submit" className="button" disabled={isLoading}>
        {isLoading ? "Uploading..." : "Upload Ad"}
      </button>
      {error && <p className="error">Error uploading ad.</p>}
      {isSuccess && <p className="success">Upload successful!</p>}
    </form>
  );
};

export default UploadAdForm;
