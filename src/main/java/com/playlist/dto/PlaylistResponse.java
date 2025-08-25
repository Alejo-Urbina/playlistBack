package com.playlist.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record PlaylistResponse(
        Long id,
        @JsonProperty("nombre")       String name,
        @JsonProperty("descripcion")  String description,
        @JsonProperty("canciones")    List<SongResponse> songs
) { }
