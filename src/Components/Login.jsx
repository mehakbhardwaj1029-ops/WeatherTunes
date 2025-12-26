import axios from "axios";
import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { toast } from "react-toastify";

const Login = () => {
  const navigate = useNavigate();

  const [credentials, setCredentials] = useState({
    email: "",
  });

  const handleChange = (e) => {
    setCredentials({
      ...credentials,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
  e.preventDefault();
  try {
    const response = await axios.post(
      `${import.meta.env.VITE_API_URL}/api/v1/login`,
      credentials,
      { withCredentials: true }
    );

    if (response.status === 200) {
      const user = response.data; 

      localStorage.setItem("email", user.email);
      localStorage.setItem("userId", user.id); 

      navigate("/home");
    }
  } catch (error) {
    toast.error("Invalid email or password", {
      style: {
        background: "#000000",
        color: "#e92929ff",
      },
    });
  }
};


  return (
    <div className="flex items-center justify-center min-h-screen bg-gradient-to-br from-red-300 via-red-300 to-white">
      <div className="bg-green-200 p-8 rounded-2xl shadow-2xl w-96 text-center border border-green-200">

        <h1 className="text-3xl font-bold mb-6 text-red-500">
          Login
        </h1>

        <form onSubmit={handleSubmit}>

          {/* Email */}
          <div className="mb-4 text-left">
            <label className="block mb-1 font-medium text-red-500">
              Email
            </label>
            <input
              type="email"
              name="email"
              placeholder="Enter your email"
              value={credentials.email}
              onChange={handleChange}
              required
              className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-red-400"
            />
          </div>


          {/* Login Button */}
          <button
            type="submit"
            className="w-full py-2 text-white font-semibold rounded-lg bg-red-400 hover:bg-red-500 transition duration-200"
          >
            Login
          </button>

          {/* Register Link */}
          <p className="mt-4 text-sm text-gray-700">
            Not Registered?{" "}
            <Link
              to="/register"
              className="text-red-500 font-semibold hover:underline cursor-pointer"
            >
              Register Here
            </Link>
          </p>
        </form>

      </div>
    </div>
  );
};

export default Login;
