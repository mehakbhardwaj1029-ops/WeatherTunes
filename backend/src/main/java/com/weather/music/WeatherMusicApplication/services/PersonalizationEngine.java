    package com.weather.music.WeatherMusicApplication.services;

    import com.weather.music.WeatherMusicApplication.entity.Song;
    import org.springframework.stereotype.Service;

    import java.util.*;
    import java.util.stream.Collectors;

    @Service
    public class PersonalizationEngine {

        public Map<String, Double> computeUserPreferenceVector(List<Map<String, Object>> likedFeatures) {
            String[] keys = {"danceability", "energy", "valence", "tempo", "acousticness"};
            Map<String, Double> avg = new HashMap<>();

            for (String key : keys) {
                double mean = likedFeatures.stream()
                        .mapToDouble(f -> ((Number) f.get(key)).doubleValue())
                        .average().orElse(0.0);
                avg.put(key, mean);
            }
            return avg;
        }

        public double cosineSimilarity(Map<String, Double> userVec, Map<String, Object> songVec) {
            String[] keys = {"danceability", "energy", "valence", "tempo", "acousticness"};
            double dot = 0, userNorm = 0, songNorm = 0;
            for (String key : keys) {
                double u = userVec.getOrDefault(key, 0.0);
                double s = ((Number) songVec.getOrDefault(key, 0.0)).doubleValue();
                dot += u * s;
                userNorm += u * u;
                songNorm += s * s;
            }
            return dot / (Math.sqrt(userNorm) * Math.sqrt(songNorm) + 1e-9);
        }

        public List<Song> personalizeMix(List<Song> likedSongs,
                                         List<Map<String, Object>> newTracks,
                                         Map<String, Double> userVector,
                                         Map<String, Map<String, Object>> newFeatures,
                                         int limit) {
            List<Map.Entry<Song, Double>> scored = newTracks.stream().map(track -> {
                        Song song = new Song(UUID.randomUUID().toString(),
                                (String) track.get("name"),
                                (String) track.get("url"),
                                (String) track.get("artist"));
                        String trackId = (String) track.get("id");
                        double score = cosineSimilarity(userVector, newFeatures.get(trackId));
                        return Map.entry(song, score);
                    }).sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                    .toList();

            List<Song> recommended = scored.stream()
                    .limit(limit)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            List<Song> finalMix = new ArrayList<>();
            finalMix.addAll(likedSongs.stream().limit(limit / 3).collect(Collectors.toList()));
            finalMix.addAll(recommended.stream().limit(limit - finalMix.size()).collect(Collectors.toList()));
            return finalMix;
        }
    }
