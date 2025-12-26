import React, { useEffect, useState } from "react";
import { useLocation } from "react-router-dom";
import axios from "axios";
import { FaHeart } from "react-icons/fa";
import { toast } from "react-toastify";

const Playlist = () => {
  const location = useLocation();
  const { city } = location.state || {};
  const [playlist, setPlaylist] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [liked, setLiked] = useState({});

  useEffect(() => {
    if (!city) {
      setError("No city provided. Please go back and enter a city.");
      setLoading(false);
      return;
    }
    const userId = localStorage.getItem("userId");
    const fetchData = async () => {
      try {
        // Fetch playlist
        const response = await axios.get(
          `${import.meta.env.VITE_API_URL}/api/v1/playlist/${city}?userId=${userId}&limit=10`
        );
        setPlaylist(response.data.songs || []);
        localStorage.setItem("weather", response.data.weather);

      } catch (err) {
        console.error(err);
        setError("Failed to load playlist or weather. Try again later.");
      } finally {
        setLoading(false);
      }
    };

    fetchData();
  }, [city]);

 const handleLike = async (song, index) => {
  try {
    setLiked((prev) => ({ ...prev, [index]: !prev[index] }));

    const userId = localStorage.getItem("userId");
    const weather = localStorage.getItem("weather");

    await axios.post(
      `${import.meta.env.VITE_API_URL}/api/v1/likes?userId=${userId}`,
      {
        weather: weather,
        song: {
          id: song.id,       
          name: song.name,
          artist: song.artist,
          url: song.url
        }
      }
      
    );
  } catch (err) {
    console.error("Error liking song:", err);
    toast.error("failed to like it")
  }
};


  if (loading) {
    return (
      <div className="flex items-center justify-center h-screen text-xl text-gray-600">
        Generating your playlist ...
      </div>
    );
  }

  if (error) {
    return (
      <div className="flex flex-col items-center justify-center h-screen text-red-500 text-center">
        <p>{error}</p>
        <a href="/" className="mt-4 text-blue-600 underline">
          Go back
        </a>
      </div>
    );
  }

  return (
    <div className="relative min-h-screen p-8 bg-gradient-to-br from-red-300 via-red-300 to-white flex flex-col items-center">
      

      {/* Heading */}
      <h1 className="text-3xl font-bold text-red-700 mb-8 drop-shadow-md">
        Your Playlist 🎶
      </h1>

      {/* Card */}
      <div className="max-w-3xl w-full bg-green-200 rounded-2xl shadow-xl p-6 border border-green-200 relative z-10">
        {playlist.length > 0 ? (
          <div className="flex flex-col divide-y divide-green-300">
            {playlist.map((song, index) => (
              <div
                key={index}
                onClick={() => window.open(song.url, "_blank")}
                className="flex items-center justify-between p-4 rounded-lg cursor-pointer hover:bg-green-100 transition"
              >
                <div>
                  <h2 className="text-lg font-semibold text-gray-800">
                    {song.name}
                  </h2>
                  <p className="text-sm text-gray-700 mt-1">{song.artist}</p>
                </div>

                <FaHeart
                  className={`text-2xl cursor-pointer ${
                    liked[index] ? "text-red-500" : "text-gray-400"
                  }`}
                  onClick={(e) => {
                    e.stopPropagation();
                    handleLike(song, index);
                  }}
                />
              </div>
            ))}
          </div>
        ) : (
          <p className="text-center text-gray-700">No songs found</p>
        )}
      </div>
    </div>
  );
};

export default Playlist;
