package com.playlist.spotify.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class SpotifyTokenResponse {
    @JsonProperty("access_token") private String accessToken;
    @JsonProperty("token_type")   private String tokenType;
    @JsonProperty("expires_in")   private long expiresIn;
    @JsonProperty("scope")        private String scope;
}
