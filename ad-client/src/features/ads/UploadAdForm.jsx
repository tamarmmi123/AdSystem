import React, { useState } from "react";
import "./UploadAdForm.css";
import { usePostAdMutation, useGetPackagesQuery } from "./apiSlice";
import { useSelector } from "react-redux";

const UploadAdForm = (props) => {
  const [file, setFile] = useState(null);
  const [selectedPackage, setSelectedPackage] = useState("Basic");
  const [postAd, { isLoading, error, isSuccess }] = usePostAdMutation();
  const { data: packages, isLoading: packagesLoading } = useGetPackagesQuery();
  const user = useSelector((state) => state.auth?.user);

  const handleSubmit = async (e) => {
    e.preventDefault();

    const fd = new FormData();
    fd.append("file", file);
    fd.append("area", String(props.area));
    if (user?.email) {
      fd.append("email", user.email);
    }
    fd.append("packageName", selectedPackage);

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
        <label>Package:</label>
        <select
          value={selectedPackage}
          onChange={(e) => setSelectedPackage(e.target.value)}
          className="package-select"
          required
          disabled={packagesLoading}
        >
          {packages?.map((pkg) => (
            <option key={pkg.name} value={pkg.name}>
              {pkg.name} - {pkg.maxDisplays} displays, {pkg.maxDays} days
            </option>
          ))}
        </select>
      </div>

      <button type="submit" className="button" disabled={isLoading || packagesLoading}>
        {isLoading ? "Uploading..." : "Upload Ad"}
      </button>
      {error && <p className="error">Error uploading ad.</p>}
      {isSuccess && <p className="success">Upload successful!</p>}
    </form>
  );
};

export default UploadAdForm;
