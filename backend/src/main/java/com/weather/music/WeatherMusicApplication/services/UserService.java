package com.weather.music.WeatherMusicApplication.services;

import com.weather.music.WeatherMusicApplication.entity.UserEntity;
import com.weather.music.WeatherMusicApplication.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserEntity register(UserEntity user){
        Optional<UserEntity> isExisting = userRepository.findByEmail(user.getEmail());
        if(isExisting.isEmpty()){
            return userRepository.save(user);
        }
        return null;
    }

    public ResponseEntity<UserEntity> login(UserEntity userEntity) {
       Optional<UserEntity> user = userRepository.findByEmail(userEntity.getEmail());
       if(user.isPresent()){
           return ResponseEntity.ok(user.get());
       }
       else{
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
       }
    }
}
