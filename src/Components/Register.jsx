import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import { toast } from "react-toastify";


const Register = () => {
  const [formData, setFormData] = useState({
    name: "",
    email: ""
  });

  const navigate = useNavigate();

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const  handleRegister = async (e) => {
    e.preventDefault();
    try {
      await axios.post(`${import.meta.env.VITE_API_URL}/api/v1/register`, formData);
      toast.success("Registration Successful");
      navigate("/login");
    } catch (error) {
      toast.error("Error in registering form");
    }
  };

  return (
    <div className="flex items-center justify-center min-h-screen bg-gradient-to-br from-red-300 via-red-300 to-white">
      <div className="bg-green-200 p-8 rounded-2xl shadow-2xl w-96 text-center border border-green-200">
        <h1 className="text-3xl font-bold mb-6 text-red-400">Register</h1>

        <input
          type="text"
          name="name"
          placeholder="Enter your name"
          value={formData.name}
          onChange={handleChange}
          className="w-full px-4 py-2 mb-4 border rounded-lg focus:outline-none focus:ring-2 focus:ring-red-400"
        />

        <input
          type="email"
          name="email"
          placeholder="Enter your email"
          value={formData.email}
          onChange={handleChange}
          className="w-full px-4 py-2 mb-4 border rounded-lg focus:outline-none focus:ring-2 focus:ring-red-400"
        />

        <button
          onClick={handleRegister}
          className="w-full py-2 text-white font-semibold rounded-lg bg-red-400 hover:bg-red-500 transition duration-200"
        >
          Register
        </button>
      </div>
    </div>
  );
};

export default Register;
