package com.playlist.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SongResponse(
        Long id,
        @JsonProperty("titulo")   String title,
        @JsonProperty("artista")  String artist,
        @JsonProperty("album")    String album,
        @JsonProperty("anno")     String releaseYear,
        @JsonProperty("genero")   String genre
) { }