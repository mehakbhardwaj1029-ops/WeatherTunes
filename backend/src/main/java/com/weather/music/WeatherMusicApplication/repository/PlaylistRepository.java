package com.weather.music.WeatherMusicApplication.repository;

import com.weather.music.WeatherMusicApplication.entity.PlaylistEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;

@Repository
public interface PlaylistRepository extends MongoRepository<PlaylistEntity,String> {
    Optional<PlaylistEntity> findByCityAndWeather(String city, String weather);
}
