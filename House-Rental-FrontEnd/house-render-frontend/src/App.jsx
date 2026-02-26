import { BrowserRouter, Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar";
import Home from "./pages/Home";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Houses from "./pages/Houses";
import ProtectedRoute from "./components/ProtectedRoute";
import OwnerRequests from "./pages/OwnerRequests";

function App() {
  return (
    <BrowserRouter>
      <div className="min-h-screen flex flex-col bg-gray-50">
        <Navbar />

        <main className="flex-1 container mx-auto px-6 py-8">
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/houses" element={ <ProtectedRoute> <Houses /> </ProtectedRoute>  }
/>
            <Route path="/login" element={<Login />} />
            <Route path="/register" element={<Register />} />
            {/* <Route path="/owner-requests" element={ <ProtectedRoute> <OwnerRequests /> </ProtectedRoute>  }
/> */}
<Route
  path="/owner/requests"
  element={
    <ProtectedRoute>
      <OwnerRequests />
    </ProtectedRoute>
  }
/>
          </Routes>
        </main>

        <footer className="bg-white shadow-inner py-4 text-center text-sm text-gray-500">
          © 2026 HouseRender — Built with React & Spring Boot
        </footer>
      </div>
    </BrowserRouter>
  );
}

export default App;