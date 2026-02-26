import { useEffect, useState } from "react";
import axios from "../api/axios";
import Card from "../components/Card";

function Houses() {
  const [houses, setHouses] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchHouses();
  }, []);

  const fetchHouses = async () => {
    try {
      const res = await axios.get("/houses");
      setHouses(res.data);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const sendRequest = async (houseId) => {
    try {
      await axios.post(`/search-requests/${houseId}`);
      alert("Request sent successfully");
    } catch {
      alert("Request failed");
    }
  };

  if (loading) {
    return <div className="text-center text-xl">Loading houses...</div>;
  }
console.log(houses);
  return (
    <div>
      <h1 className="text-4xl font-bold mb-8">Available Houses</h1>

      <div className="grid md:grid-cols-3 gap-10">
        {houses.map((house) => (
          <Card
            key={house.id}
            house={house}
            onRequest={sendRequest}
          />
        ))}
      </div>
    </div>
  );
}

export default Houses;