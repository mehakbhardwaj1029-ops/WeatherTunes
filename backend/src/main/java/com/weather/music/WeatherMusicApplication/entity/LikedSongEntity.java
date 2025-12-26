package com.weather.music.WeatherMusicApplication.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Document(collection = "liked_songs")
public class LikedSongEntity {

    @Id
    private String id;
    private UUID userId;
    private String weather;
    private List<Song> songs;
}
