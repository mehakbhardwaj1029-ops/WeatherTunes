package com.weather.music.WeatherMusicApplication.services;

import com.weather.music.WeatherMusicApplication.entity.LikedSongEntity;
import com.weather.music.WeatherMusicApplication.entity.Song;
import com.weather.music.WeatherMusicApplication.repository.LikedSongsRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@AllArgsConstructor
public class LikeService {

    private final LikedSongsRepository likedSongsRepository;

    public ResponseEntity<?> likeSong(Map<String, Object> body, UUID userId) {

        String weather = ((String) body.get("weather")).toLowerCase();

        Map<String, Object> track = (Map<String, Object>) body.get("song");

        // Use track's original ID
        Song newSong = Song.builder()
                .id((String) track.get("id"))
                .name((String) track.get("name"))
                .url((String) track.get("url"))
                .artist((String) track.get("artist"))
                .build();

        LikedSongEntity existing = likedSongsRepository
                .findByUserIdAndWeather(userId, weather)
                .stream()
                .findFirst()
                .orElse(null);

        if (existing != null) {

            // Avoid duplicates
            boolean exists = existing.getSongs()
                    .stream()
                    .anyMatch(s -> s.getId().equals(newSong.getId()));

            if (!exists) {
                existing.getSongs().add(newSong);
                likedSongsRepository.save(existing);
            }

        } else {
            existing = LikedSongEntity.builder()
                    .userId(userId)
                    .weather(weather)
                    .songs(new ArrayList<>(List.of(newSong)))
                    .build();
            likedSongsRepository.save(existing);
        }

        return ResponseEntity.ok(Map.of("message", "Song liked successfully"));
    }
}
