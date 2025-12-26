package com.weather.music.WeatherMusicApplication.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Song {

    @Id
    private String id;
    private String name;
    private String url;
    private String artist;



}
