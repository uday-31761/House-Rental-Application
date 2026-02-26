import { Link } from "react-router-dom";

function Home() {
  return (
    <div className="flex flex-col items-center text-center mt-24">

      <div className="bg-white/70 backdrop-blur-xl p-16 rounded-3xl shadow-2xl max-w-4xl">

        <h1 className="text-6xl font-extrabold mb-6 bg-gradient-to-r from-blue-600 to-indigo-600 text-transparent bg-clip-text">
          Discover Your Dream Rental Home
        </h1>

        <p className="text-gray-600 text-lg mb-10">
          Secure. Fast. Modern. Built with Spring Boot & React.
        </p>

        <div className="flex justify-center gap-6">
          <Link
            to="/houses"
            className="bg-blue-600 text-white px-8 py-3 rounded-2xl shadow hover:scale-105 hover:shadow-lg transition"
          >
            Browse Houses
          </Link>

          <Link
            to="/register"
            className="border border-blue-600 text-blue-600 px-8 py-3 rounded-2xl hover:bg-blue-50 transition"
          >
            Create Account
          </Link>
        </div>
      </div>
    </div>
  );
}

export default Home;