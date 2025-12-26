package com.weather.music.WeatherMusicApplication.services;

import com.weather.music.WeatherMusicApplication.entity.LikedSongEntity;
import com.weather.music.WeatherMusicApplication.entity.PlaylistEntity;
import com.weather.music.WeatherMusicApplication.entity.Song;
import com.weather.music.WeatherMusicApplication.repository.LikedSongsRepository;
import com.weather.music.WeatherMusicApplication.repository.PlaylistRepository;
import com.weather.music.WeatherMusicApplication.services.PersonalizationEngine;
import com.weather.music.WeatherMusicApplication.services.SpotifyService;
import com.weather.music.WeatherMusicApplication.services.WeatherService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PlaylistService {

    private final SpotifyService spotifyService;
    private final WeatherService weatherService;
    private final LikedSongsRepository likedSongsRepository;
    private final PlaylistRepository playlistRepository;

    private final PersonalizationEngine aiEngine ;

    public PlaylistEntity generatePersonalizedPlaylist(String city, UUID userId, int limit) {
        //Get weather info
        Map<String, Object> weatherData = weatherService.getWeather(city).block();
        String weatherMain = ((List<Map<String, Object>>) weatherData.get("weather"))
                .get(0).get("main").toString().toLowerCase();

        String mood = mapWeatherToMood(weatherMain);

        //  Get liked songs
        List<LikedSongEntity> likedList = likedSongsRepository.findByUserIdAndWeather(userId, weatherMain);
        List<Song> likedSongs = likedList.isEmpty() ? List.of() : likedList.get(0).getSongs();

        if (likedSongs.isEmpty()) {
            // fallback to basic weather-based playlist
            return generatePlaylistWithoutAI(city, mood, userId, limit);
        }

        //  Fetch features of liked songs
        List<String> likedIds = likedSongs.stream().map(Song::getId).toList();
        Map<String, Map<String, Object>> likedFeatures = spotifyService.getAudioFeatures(likedIds);

        // Compute user preference
        Map<String, Double> userVector = aiEngine.computeUserPreferenceVector(new ArrayList<>(likedFeatures.values()));

        // Fetch new songs + features
        List<Map<String, Object>> newTracks = spotifyService.searchTracks(mood, limit * 2);
        List<String> newIds = newTracks.stream().map(t -> (String) t.get("id")).toList();
        Map<String, Map<String, Object>> newFeatures = spotifyService.getAudioFeatures(newIds);

        // Mix intelligently
        List<Song> finalSongs = aiEngine.personalizeMix(likedSongs, newTracks, userVector, newFeatures, limit);

        PlaylistEntity playlist = PlaylistEntity.builder()
                .userId(userId)
                .city(city)
                .weather(weatherMain)
                .songs(finalSongs)
                .build();

        return playlistRepository.save(playlist);
    }

    private PlaylistEntity generatePlaylistWithoutAI(String city, String mood, UUID userId, int limit) {
        // fallback when user has no liked songs yet
        Map<String, Object> weatherData = weatherService.getWeather(city).block();
        String weatherMain = ((List<Map<String, Object>>) weatherData.get("weather"))
                .get(0).get("main").toString().toLowerCase();

        List<Map<String, Object>> newTracks = spotifyService.searchTracks(mood, limit);
        List<Song> newSongs = newTracks.stream()
                .map(track -> new Song(UUID.randomUUID().toString(),
                        (String) track.get("name"),
                        (String) track.get("url"),
                        (String) track.get("artist")))
                .collect(Collectors.toList());

        PlaylistEntity playlist = PlaylistEntity.builder()
                .userId(userId)
                .city(city)
                .weather(weatherMain)
                .songs(newSongs)
                .build();

        return playlistRepository.save(playlist);
    }

    private String mapWeatherToMood(String weatherMain) {
        switch (weatherMain.toLowerCase()) {
            case "rain":
            case "drizzle":
            case "thunderstorm":
                return "bollywood-soft | english-chill";
            case "clear":
                return "bollywood-pop | english-upbeat-pop";
            case "clouds":
                return "bollywood-soft-romantic | english-indie-soft";
            case "snow":
                return "bollywood-acoustic | english-warm-acoustic";
            case "mist":
            case "fog":
                return "bollywood-instrumental | english-ambient";
            case "extreme":
            case "tornado":
                return "bollywood-dance | english-edm";
            default:
                return "bollywood-pop | english-pop";

        }
    }

}
