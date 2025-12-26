package com.weather.music.WeatherMusicApplication.controller;

import com.weather.music.WeatherMusicApplication.entity.LikedSongEntity;
import com.weather.music.WeatherMusicApplication.entity.Song;
import com.weather.music.WeatherMusicApplication.repository.LikedSongsRepository;
import com.weather.music.WeatherMusicApplication.services.LikeService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/likes")
public class LikeController {

    private final LikedSongsRepository likedSongRepository;
    private final LikeService likeService;

    @PostMapping
    public ResponseEntity<?> likeSong(@RequestBody Map<String, Object> body, @RequestParam UUID userId) {
       return likeService.likeSong(body,userId);
    }

    @GetMapping
    public ResponseEntity<?> getLikedSongs(@RequestParam UUID userId,
                                           @RequestParam String weather) {
        List<LikedSongEntity> likedSongs = likedSongRepository.findByUserIdAndWeather(userId, weather);
        return ResponseEntity.ok(likedSongs);
    }
}