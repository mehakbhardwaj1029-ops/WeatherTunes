package com.weather.music.WeatherMusicApplication.repository;

import com.weather.music.WeatherMusicApplication.entity.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends MongoRepository<UserEntity,UUID> {

    Optional<UserEntity> findByEmail(String email);
}
