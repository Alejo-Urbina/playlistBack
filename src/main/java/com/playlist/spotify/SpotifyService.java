package com.playlist.spotify;

import com.playlist.spotify.dto.SpotifyCategoriesResponse;
import com.playlist.spotify.dto.SpotifyGenresResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Optional;

@Service
public class SpotifyService {

    private final RestTemplate restTemplate;
    private final SpotifyAuthClient authClient;
    private final SpotifyProperties props;

    public SpotifyService(RestTemplate restTemplate, SpotifyAuthClient authClient, SpotifyProperties props) {
        this.restTemplate = restTemplate;
        this.authClient = authClient;
        this.props = props;
    }

    public List<String> getAvailableGenres() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(authClient.getAccessToken());
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        HttpEntity<Void> req = new HttpEntity<>(headers);

        String seedsUrl = UriComponentsBuilder
                .fromHttpUrl(props.getApiBaseUrl().trim())
                .path("/recommendations/available-genre-seeds")
                .toUriString();

        try {
            ResponseEntity<SpotifyGenresResponse> resp = restTemplate.exchange(
                    seedsUrl, HttpMethod.GET, req, SpotifyGenresResponse.class
            );
            return Optional.ofNullable(resp.getBody())
                    .map(SpotifyGenresResponse::getGenres)
                    .orElse(List.of());
        } catch (RestClientResponseException e) {
            if (e.getRawStatusCode() == 404) {
                return fetchCategoriesAsGenres(req);
            }
            throw new RuntimeException("Spotify API error: " + e.getRawStatusCode() + " " + e.getStatusText()
                    + " | url=" + seedsUrl + " | body=" + e.getResponseBodyAsString(), e);
        }
    }

    private List<String> fetchCategoriesAsGenres(HttpEntity<Void> req) {
        String url = UriComponentsBuilder
                .fromHttpUrl(props.getApiBaseUrl().trim())
                .path("/browse/categories")
                .queryParam("country", "US")     // ajusta si quieres
                .queryParam("locale", "es_ES")   // nombres en español
                .queryParam("limit", 50)
                .toUriString();

        ResponseEntity<SpotifyCategoriesResponse> resp = restTemplate.exchange(
                url, HttpMethod.GET, req, SpotifyCategoriesResponse.class
        );

        return Optional.ofNullable(resp.getBody())
                .map(SpotifyCategoriesResponse::getCategories)
                .map(SpotifyCategoriesResponse.Categories::getItems)
                .orElse(List.of())
                .stream()
                .map(SpotifyCategoriesResponse.CategoryItem::getName)
                .toList();
    }
}
