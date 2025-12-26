import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

const Home = () => {
  const [city, setCity] = useState("");
  const navigate = useNavigate();

  const handleGenerate = () => {
    if (city.trim() === "") {
      alert("Please enter your city");
      return;
    }
    navigate("/playlist", { state: { city } });
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-red-300 via-red-300 to-white text-gray-800 relative">

      {/* Left big faded text */}
      <div className="absolute left-6 top-1/2 -translate-y-1/2 text-red-200 text-7xl rotate-90 opacity-40 font-bold pointer-events-none">
       
      </div>

      {/* Right big faded text */}
      <div className="absolute right-6 top-1/2 -translate-y-1/2 text-red-200 text-7xl -rotate-90 opacity-40 font-bold pointer-events-none">
        MUSIC
      </div>

      {/* Navbar */}
      <header className="flex justify-between items-center px-10 py-6">
        <h1 className="text-2xl font-extrabold tracking-wider text-red-700 drop-shadow">
          WeatherBeats 
        </h1>
       
      </header>

      {/* Hero Section */}
      <section className="px-10 mt-10 md:flex md:items-center md:justify-between">
        
        {/* Left Side Content */}
        <div className="md:w-1/2 space-y-6 animate-fadeIn">
          <h2 className="text-6xl font-black leading-tight text-red-800 drop-shadow">
            Weather-Based <br /> Playlists 🎶
          </h2>

          <p className="text-lg text-red-700/80 font-medium">
            Discover music that matches your weather — warm sunny vibes, cool night beats, rainy chill songs, and more.
          </p>

          {/* Input Card */}
          <div className="bg-white/80 backdrop-blur-xl p-6 rounded-2xl shadow-xl border border-red-200 w-full max-w-md">
            <label className="font-semibold text-red-700">Enter City</label>
            <input
              type="text"
              placeholder="E.g., Delhi, Mumbai, Bangalore"
              value={city}
              onChange={(e) => setCity(e.target.value)}
              className="w-full px-4 py-3 mt-2 mb-4 border rounded-xl focus:outline-none focus:ring-2 focus:ring-red-400"
            />

            <button
              onClick={handleGenerate}
              className="w-full py-3 bg-red-500 text-white font-bold rounded-xl hover:bg-red-600 transition shadow-md"
            >
              Generate My Playlist 🎧
            </button>
          </div>
        </div>

        {/* Right Illustration */}
        <div className="md:w-1/2 flex justify-center mt-10 md:mt-0 animate-slideUp">
          <img
            src="https://cdn-icons-png.flaticon.com/512/1163/1163661.png"
            alt="music weather"
            className="w-80 drop-shadow-2xl opacity-90"
          />
        </div>
      </section>

      {/* Features */}
      <section className="mt-20 px-10 pb-20">
        <h3 className="text-3xl font-extrabold mb-10 text-center text-red-700 drop-shadow">
          Why WeatherBeats?
        </h3>

        <div className="grid md:grid-cols-3 gap-8">
          
          <div className="bg-white/60 p-6 rounded-xl shadow backdrop-blur-md hover:shadow-lg transition border border-red-200">
            <h4 className="text-xl font-bold mb-2 text-red-700">🎵 Mood-Based Music</h4>
            <p className="text-gray-700">Playlists curated for your mood and weather.</p>
          </div>

          <div className="bg-white/60 p-6 rounded-xl shadow backdrop-blur-md hover:shadow-lg transition border border-red-200">
            <h4 className="text-xl font-bold mb-2 text-red-700">🌍 City Specific</h4>
            <p className="text-gray-700">Generated using real-time weather from your city.</p>
          </div>

          <div className="bg-white/60 p-6 rounded-xl shadow backdrop-blur-md hover:shadow-lg transition border border-red-200">
            <h4 className="text-xl font-bold mb-2 text-red-700">⚡ Instant</h4>
            <p className="text-gray-700">Your playlist gets ready in just seconds.</p>
          </div>

        </div>
      </section>
    </div>
  );
};

export default Home;
