import { useState } from "react";
import { FaMapMarkerAlt } from "react-icons/fa";
import { IoClose } from "react-icons/io5";

function Card({ house, onRequest }) {

  const role = localStorage.getItem("role");
  const [showDetails, setShowDetails] = useState(false);
  const [showVideo, setShowVideo] = useState(false);

  const openMaps = () => {
    const url = `https://www.google.com/maps?q=${house.latitude},${house.longitude}`;
    window.open(url, "_blank");
  };

  return (
    <>
      {/* ===== LIST CARD ===== */}
      <div className="bg-white rounded-2xl shadow-md hover:shadow-xl transition p-6">

        <div className="flex justify-between items-center mb-3">
          <h2
            onClick={() => setShowDetails(true)}
            className="text-xl font-semibold text-blue-600 cursor-pointer hover:underline"
          >
            {house.title}
          </h2>

          <span
            className={`px-3 py-1 text-xs rounded-full ${
              house.status === "AVAILABLE"
                ? "bg-green-100 text-green-600"
                : "bg-red-100 text-red-600"
            }`}
          >
            {house.status}
          </span>
        </div>

        <p className="flex items-center gap-2 text-gray-500 mb-2">
          <FaMapMarkerAlt /> {house.address}
        </p>

        <div className="flex justify-between items-center mt-4">
          <span className="text-2xl font-bold text-blue-600">
            ₹ {house.price}
          </span>

          <button
            onClick={openMaps}
            className="bg-gray-100 px-4 py-2 rounded-lg hover:bg-gray-200 transition"
          >
            View on Maps
          </button>
        </div>

        {role === "SEEKER" && house.status === "AVAILABLE" && (
          <button
            onClick={() => onRequest(house.id)}
            className="w-full mt-4 bg-blue-600 text-white py-2 rounded-lg hover:bg-blue-700 transition"
          >
            Send Request
          </button>
        )}
      </div>

      {/* ===== DETAILS POPUP ===== */}
      {showDetails && (
        <div className="fixed inset-0 bg-black/50 flex justify-center items-center z-50">

          <div className="bg-white rounded-3xl shadow-2xl w-[500px] p-8 relative">

            <button
              onClick={() => setShowDetails(false)}
              className="absolute top-4 right-4 text-gray-500 hover:text-black text-2xl"
            >
              <IoClose />
            </button>

            <h2 className="text-2xl font-bold mb-4">
              {house.title}
            </h2>

            <p className="text-gray-600 mb-3">
              {house.description}
            </p>

            <div className="mb-2">
              <strong>Capacity:</strong> {house.capacity}
            </div>

            <div className="mb-4">
              <strong>Year Built:</strong> {house.yearBuilt}
            </div>

            {/* Video Access Logic */}
            {(role === "OWNER" || house.canViewVideo) && (
              <button
                onClick={() => setShowVideo(true)}
                className="bg-blue-600 text-white px-6 py-2 rounded-xl hover:bg-blue-700 transition"
              >
                View Video
              </button>
            )}

            {role === "SEEKER" && !house.canViewVideo && (
              <p className="text-sm text-gray-400 mt-2">
                Video available after request approval
              </p>
            )}
          </div>
        </div>
      )}

      {/* ===== VIDEO POPUP ===== */}
      {showVideo && (
  <div className="fixed inset-0 bg-black/80 flex items-center justify-center z-50 p-4">
    
    <div className="relative w-full max-w-4xl">
      
      {/* Close Button on Video */}
      <button
        onClick={() => setShowVideo(false)}
        className="absolute top-3 right-3 z-10 bg-black/60 hover:bg-black text-white p-2 rounded-full transition"
      >
        <IoClose size={22} />
      </button>

      {/* Video */}
      <video
        src={house.videoUrl}
        controls
        autoPlay
        className="w-full h-auto max-h-[85vh] rounded-2xl shadow-2xl"
      />
    </div>
  </div>
)}
    </>
  );
}

export default Card;