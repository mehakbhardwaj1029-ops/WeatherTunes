package com.weather.music.WeatherMusicApplication.repository;

import com.weather.music.WeatherMusicApplication.entity.LikedSongEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface LikedSongsRepository extends MongoRepository<LikedSongEntity,String> {
    List<LikedSongEntity> findByUserIdAndWeather(UUID userId, String weather);

}
