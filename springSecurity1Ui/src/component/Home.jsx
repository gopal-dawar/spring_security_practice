import React from "react";
import { useNavigate } from "react-router-dom";

function Home() {
  const navigate = useNavigate();

  const handleLogout = () => {
    sessionStorage.removeItem("authToken");
    navigate("/login");
  };

  return (
    <div className="min-h-screen bg-gray-100">
      {/* Navbar */}
      <nav className="flex justify-between items-center bg-blue-600 text-white p-4 shadow">
        <h1 className="text-2xl font-bold">Medicine Store</h1>

        <button
          onClick={handleLogout}
          className="bg-red-500 hover:bg-red-600 px-4 py-2 rounded font-semibold"
        >
          Logout
        </button>
      </nav>

      {/* Main Content */}
      <div className="flex flex-col items-center justify-center mt-20">
        <h2 className="text-4xl font-bold text-gray-800 mb-4">
          Welcome to Medicine Store
        </h2>

        <p className="text-gray-600 text-lg">
          Manage medicines, inventory and orders easily.
        </p>

        {/* Cards Section */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mt-10">
          <div className="bg-white p-6 rounded-lg shadow hover:shadow-lg">
            <h3 className="text-xl font-semibold mb-2">Add Medicine</h3>
            <p className="text-gray-600">Add new medicines to the store.</p>
          </div>

          <div className="bg-white p-6 rounded-lg shadow hover:shadow-lg">
            <h3 className="text-xl font-semibold mb-2">View Medicines</h3>
            <p className="text-gray-600">Check available medicines.</p>
          </div>

          <div className="bg-white p-6 rounded-lg shadow hover:shadow-lg">
            <h3 className="text-xl font-semibold mb-2">Orders</h3>
            <p className="text-gray-600">Manage medicine orders.</p>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Home;
