package com.weather.music.WeatherMusicApplication.controller;

import com.weather.music.WeatherMusicApplication.entity.PlaylistEntity;
import com.weather.music.WeatherMusicApplication.services.PlaylistService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/playlist")
public class  PlaylistController {

    private final PlaylistService playlistService;

    @GetMapping("/{city}")
    public ResponseEntity<PlaylistEntity> getPlaylist(@PathVariable String city,
                                      @RequestParam(required = false) UUID userId,
                                      @RequestParam(defaultValue = "10") int limit) {

        PlaylistEntity playlist = playlistService.generatePersonalizedPlaylist(city,userId,limit);
        return ResponseEntity.ok(playlist);
    }
}
