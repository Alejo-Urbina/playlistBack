package com.playlist.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record CreateSongRequest(
        @JsonProperty("titulo")     @NotBlank String title,
        @JsonProperty("artista")    @NotBlank String artist,
        @JsonProperty("album")      @NotBlank String album,
        @JsonProperty("anno")       @NotBlank String releaseYear,
        @JsonProperty("genero")     @NotBlank String genre
) { }
