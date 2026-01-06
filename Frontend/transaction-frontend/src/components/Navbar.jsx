import { useNavigate } from "react-router-dom";

function Navbar() {
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/login");
  };

  return (
    <div className="bg-indigo-600 text-white px-4 py-3 flex items-center justify-between shadow">
      <h1 className="text-lg font-bold">
        💳 Transaction Manager
      </h1>

      <button
        onClick={handleLogout}
        className="bg-white text-indigo-600 px-3 py-1 rounded-lg font-semibold hover:bg-gray-100 transition"
      >
        Logout
      </button>
    </div>
  );
}

export default Navbar;
