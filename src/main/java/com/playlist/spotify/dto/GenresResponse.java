package com.playlist.spotify.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record GenresResponse(
        @JsonProperty("generos") List<String> generos
) { }