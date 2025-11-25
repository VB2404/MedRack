import { useEffect, useState } from "react";
import { getToken } from "../utils/auth";
import FileSelector from "./FileSelector";
import UploadButton from "./UploadButton";
import ErrorMessage from "./ErrorMessage";
import SuccessResult from "./SuccessResult";
import UploadHistory from "./UploadHistory";
import pinataLogo from "./pictures/0be08dc9-e923-4691-8454-8b495ba52937.png";

const PinataUploader = () => {
  const [selectedFile, setSelectedFile] = useState(null);
  const [uploading, setUploading] = useState(false);
  const [uploadResult, setUploadResult] = useState(null);
  const [error, setError] = useState(null);
  const [uploadHistory, setUploadHistory] = useState([]);

  // Copy to clipboard
  const copyToClipboard = (text) => {
    if (!text) return;
    navigator.clipboard.writeText(text);
  };

  // Format file size
  const formatFileSize = (bytes) => {
    if (!bytes) return "0 B";
    if (bytes < 1024) return bytes + " B";
    if (bytes < 1024 * 1024) return (bytes / 1024).toFixed(2) + " KB";
    return (bytes / (1024 * 1024)).toFixed(2) + " MB";
  };

  // Fetch upload history
  useEffect(() => {
    const fetchHistory = async () => {
      try {
        const token = getToken();
        if (!token) throw new Error("No auth token found");

        const res = await fetch("http://localhost:8080/api/history/my", {
          method: "GET",
          headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${token}`,
          },
        });

        if (!res.ok) {
          const errText = await res.text();
          throw new Error(`History fetch failed: ${res.status} - ${errText}`);
        }

        const data = await res.json();
        setUploadHistory(Array.isArray(data) ? data : []);
      } catch (err) {
        console.error("History fetch error:", err);
        setError("Failed to load history. Please login again.");
        setUploadHistory([]);
      }
    };

    fetchHistory();
  }, []);

  const handleFileSelect = (e) => {
    setSelectedFile(e.target.files[0]);
    setError(null);
    setUploadResult(null);
  };

  const handleUpload = async () => {
    if (!selectedFile) {
      setError("Please select a file to upload");
      return;
    }

    setUploading(true);
    setError(null);

    try {
      const formData = new FormData();
      formData.append("file", selectedFile);

      const token = getToken();
      if (!token) throw new Error("No auth token found");

      const res = await fetch("http://localhost:8080/api/pinata/upload", {
        method: "POST",
        headers: {
          Authorization: `Bearer ${token}`,
        },
        body: formData,
      });

      if (!res.ok) {
        const errText = await res.text();
        throw new Error(`Upload failed: ${res.status} - ${errText}`);
      }

      const result = await res.json();
      setUploadResult(result);

      // prepend new upload to history
      setUploadHistory((prev) => [
        {
          id: Date.now(),
          fileName: selectedFile.name,
          cid: result.IpfsHash,
          timestamp: new Date().toLocaleString(),
          size: selectedFile.size,
        },
        ...prev,
      ]);
    } catch (err) {
      console.error("Upload error:", err);
      setError(err.message);
    } finally {
      setUploading(false);
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center relative overflow-hidden px-2 sm:px-4">
      {/* Beautiful animated gradient background */}
      <div className="absolute inset-0 z-0">
        <div className="w-full h-full bg-gradient-to-br from-blue-100 via-blue-300 to-blue-500 animate-gradient-x" />
        <svg
          className="absolute top-0 left-0 w-full h-full opacity-20"
          xmlns="http://www.w3.org/2000/svg"
        >
          <defs>
            <radialGradient id="radial" cx="50%" cy="50%" r="80%">
              <stop offset="0%" stopColor="#60a5fa" />
              <stop offset="100%" stopColor="#3b82f6" stopOpacity="0" />
            </radialGradient>
          </defs>
          <rect width="100%" height="100%" fill="url(#radial)" />
        </svg>
      </div>
      <div className="max-w-2xl mx-auto w-full z-10">
        <div className="mb-8 sm:mb-10 text-center">
          <div className="inline-flex items-center justify-center mb-4">
            <img
              src={pinataLogo}
              alt="Pinata"
              className="w-16 h-16 sm:w-20 sm:h-20 rounded-full object-cover shadow-lg"
              style={{ background: "#fff" }}
            />
          </div>
          <h2 className="text-2xl sm:text-4xl font-extrabold text-gray-900 mb-2 tracking-tight">
            MedRack
          </h2>
          <p className="text-gray-500 text-base sm:text-lg">
            Keep your health records healthy
          </p>
        </div>
        <div className="bg-white rounded-2xl shadow-xl p-4 sm:p-8 mb-6 sm:mb-10 border border-gray-100">
          <FileSelector
            selectedFile={selectedFile}
            onFileSelect={handleFileSelect}
            formatFileSize={formatFileSize}
          />
          <UploadButton
            uploading={uploading}
            disabled={!selectedFile}
            onClick={handleUpload}
          />
          <ErrorMessage message={error} />
          <SuccessResult
            uploadResult={uploadResult}
            copyToClipboard={copyToClipboard}
            formatFileSize={formatFileSize}
          />
        </div>
        <div className="bg-white rounded-xl shadow p-3 sm:p-6 border border-gray-100">
          <UploadHistory history={uploadHistory} />
        </div>
      </div>
    </div>
  );
};

export default PinataUploader;
