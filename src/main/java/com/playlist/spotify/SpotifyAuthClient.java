package com.playlist.spotify;

import com.playlist.spotify.dto.SpotifyTokenResponse;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class SpotifyAuthClient {

    private final RestTemplate restTemplate;
    private final SpotifyProperties props;

    private final AtomicReference<String> cachedToken = new AtomicReference<>();
    private volatile long expiresAtMs = 0L;

    public SpotifyAuthClient(RestTemplate restTemplate, SpotifyProperties props) {
        this.restTemplate = restTemplate;
        this.props = props;
    }

    public synchronized String getAccessToken() {
        long now = System.currentTimeMillis();
        if (cachedToken.get() != null && now < (expiresAtMs - 30_000)) {
            return cachedToken.get();
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(props.getClientId(), props.getClientSecret(), StandardCharsets.UTF_8);
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "client_credentials");

        HttpEntity<MultiValueMap<String, String>> req = new HttpEntity<>(form, headers);

        try {
            ResponseEntity<SpotifyTokenResponse> resp = restTemplate.postForEntity(
                    props.getAccountsBaseUrl() + "/api/token",
                    req,
                    SpotifyTokenResponse.class
            );
            SpotifyTokenResponse body = Objects.requireNonNull(resp.getBody(), "empty token body");
            cachedToken.set(body.getAccessToken());
            expiresAtMs = now + (body.getExpiresIn() * 1000L);
            return cachedToken.get();
        } catch (RestClientResponseException e) {
            throw new RuntimeException("Spotify auth error: " + e.getRawStatusCode() + " " + e.getStatusText()
                    + " | body=" + e.getResponseBodyAsString(), e);
        }
    }
}
