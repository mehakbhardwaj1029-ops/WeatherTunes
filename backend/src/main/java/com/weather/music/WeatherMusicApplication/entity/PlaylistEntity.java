package com.weather.music.WeatherMusicApplication.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.catalina.LifecycleState;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "playlists")
public class PlaylistEntity {

    @Id
    private String id;
    private UUID userId;
    private String city;
    private String weather;
    private List<Song> songs;
    private Map<String ,List<String>> likedSongs;

}
