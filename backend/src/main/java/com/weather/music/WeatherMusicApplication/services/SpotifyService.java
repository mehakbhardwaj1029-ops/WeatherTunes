package com.weather.music.WeatherMusicApplication.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.aggregation.VariableOperators;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.HttpHeaders;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;


@Service
public class SpotifyService {

    @Value("${spotify.client.id}")
    private String clientId;

    @Value("${spotify.client.secret}")
    private String clientSecret;

    private String accessToken;
    private final WebClient webClient = WebClient.create();

    public void fetchAccessToken(){
        String credentials = clientId + ":" + clientSecret;
        String encodedCredentials = java.util.Base64.getEncoder().encodeToString(credentials.getBytes());

        Map<String,Object> tokenResponse = webClient.post()
                .uri("https://accounts.spotify.com/api/token")
                .header(HttpHeaders.AUTHORIZATION, "Basic " + encodedCredentials)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .bodyValue("grant_type=client_credentials")
                .retrieve()
                .bodyToMono(Map.class)
                .block();
        accessToken = (String) tokenResponse.get("access_token");
    }

    public List<Map<String, Object>> searchTracks(String query, int limit) {
        if(accessToken==null){
            fetchAccessToken();
        }

        Map<String,Object> response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.spotify.com")
                        .path("/v1/search")
                        .queryParam("q",query)
                        .queryParam("type","track")
                        .queryParam("limit",limit)
                        .build())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " +accessToken)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        Map<String,Object> tracksObj = (Map<String,Object>) response.get("tracks");
        List<Map<String, Object>> items = (List<Map<String,Object>>) tracksObj.get("items");


       return items.stream()
               .map(item -> Map.of(
                       "name",((Map<String,Object>) item).get("name"),
                       "artist", ((List<Map<String, Object>>) ((Map<String, Object>) item).get("artists"))
                               .get(0).get("name"),

                       "url",((Map<String,Object>) ((Map<String,Object>) item).get("external_urls")).get("spotify")
               ))
        .collect(Collectors.toList());
    }

    public Map<String, Map<String, Object>> getAudioFeatures(List<String> ids) {
        if (accessToken == null) {
            fetchAccessToken();
        }

        String joinedIds = String.join(",", ids);

        Map<String, Object> response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.spotify.com")
                        .path("/v1/audio-features")
                        .queryParam("ids", joinedIds)
                        .build())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        List<Map<String, Object>> featuresList = (List<Map<String, Object>>) response.get("audio_features");
        Map<String, Map<String, Object>> features = new HashMap<>();

        if (featuresList != null) {
            for (Map<String, Object> f : featuresList) {
                if (f != null && f.get("id") != null) {
                    String id = (String) f.get("id");
                    // Extract only useful fields
                    features.put(id, Map.of(
                            "danceability", f.getOrDefault("danceability", 0.0),
                            "energy", f.getOrDefault("energy", 0.0),
                            "valence", f.getOrDefault("valence", 0.0),
                            "tempo", f.getOrDefault("tempo", 0.0),
                            "acousticness", f.getOrDefault("acousticness", 0.0)
                    ));
                }
            }
        }
        return features;
    }
    private <T> T withTokenRetry(Supplier<T> apiCall) {
        try {
            return apiCall.get();
        } catch (Exception e) {
            // Retry once after refreshing token
            fetchAccessToken();
            return apiCall.get();
        }
    }

}
