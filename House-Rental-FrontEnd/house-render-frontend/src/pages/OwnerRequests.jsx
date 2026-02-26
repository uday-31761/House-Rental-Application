import { useEffect, useState } from "react";
import axios from "axios";

function OwnerRequests() {

  const [requests, setRequests] = useState([]);
  const token = localStorage.getItem("token");

  const fetchRequests = async () => {
    try {
      const res = await axios.get(
        "http://localhost:8080/api/search-requests",
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      );
      setRequests(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const respond = async (id, status) => {
    try {
      await axios.patch(
        `http://localhost:8080/api/search-requests/${id}/status?status=${status}`,
        {},
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      );

      fetchRequests(); // refresh after action
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => {
    fetchRequests();
  }, []);

  return (
    <div className="min-h-screen bg-gray-50 p-10">

      <h1 className="text-3xl font-bold mb-8">
        Incoming Requests
      </h1>

      {requests.length === 0 ? (
        <p className="text-gray-500">No requests yet.</p>
      ) : (
        <div className="space-y-6">

          {requests.map((req) => (

            <div
              key={req.id}
              className="bg-white rounded-2xl shadow-md p-6 flex justify-between items-center"
            >
              <div>
                <h2 className="text-xl font-semibold">
                  {req.house.title}
                </h2>

                <p className="text-gray-500">
                  Requested by: {req.seeker.username}
                </p>

                <p className="text-sm mt-1">
                  Status: 
                  <span className={`ml-2 font-medium ${
                    req.status === "PENDING"
                      ? "text-yellow-600"
                      : req.status === "ACCEPTED"
                      ? "text-green-600"
                      : "text-red-600"
                  }`}>
                    {req.status}
                  </span>
                </p>
              </div>

              {req.status === "PENDING" && (
                <div className="flex gap-4">

                  <button
                    onClick={() => respond(req.id, "ACCEPTED")}
                    className="bg-green-600 text-white px-4 py-2 rounded-lg hover:bg-green-700 transition"
                  >
                    Accept
                  </button>

                  <button
                    onClick={() => respond(req.id, "REJECTED")}
                    className="bg-red-600 text-white px-4 py-2 rounded-lg hover:bg-red-700 transition"
                  >
                    Reject
                  </button>

                </div>
              )}

            </div>

          ))}

        </div>
      )}
    </div>
  );
}

export default OwnerRequests;