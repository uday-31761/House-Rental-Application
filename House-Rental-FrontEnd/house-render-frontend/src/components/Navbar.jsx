import { Link, useNavigate } from "react-router-dom";
import { FaHome } from "react-icons/fa";

function Navbar() {
  const navigate = useNavigate();
  const role = localStorage.getItem("role");

  const logout = () => {
    localStorage.clear();
    navigate("/login");
  };
  

  return (
    <nav className="backdrop-blur-md bg-white/70 sticky top-0 z-50 border-b border-white/40 shadow-sm">
      <div className="container mx-auto px-8 py-4 flex justify-between items-center">

        <Link to="/" className="flex items-center gap-3 text-2xl font-bold text-blue-700">
          <div className="bg-blue-600 text-white p-2 rounded-lg shadow">
            <FaHome />
          </div>
          HouseRender
        </Link>

        <div className="flex gap-8 items-center text-gray-700 font-medium">

          <Link to="/houses" className="hover:text-blue-600 transition">
            Explore
          </Link>

          {role === "OWNER" && (
  <Link
    to="/owner/requests"
    className="hover:text-blue-600"
  >
    Requests
  </Link>
)}

          {!role && (
            <>
              <Link to="/login" className="hover:text-blue-600">
                Login
              </Link>

              <Link
                to="/register"
                className="bg-blue-600 text-white px-5 py-2 rounded-xl shadow hover:shadow-lg hover:scale-105 transition"
              >
                Get Started
              </Link>
            </>
          )}

          {role && (
            <button
              onClick={logout}
              className="bg-red-500 text-white px-4 py-2 rounded-xl shadow hover:bg-red-600 transition"
            >
              Logout
            </button>
          )}
        </div>
      </div>
    </nav>
  );
}

export default Navbar;