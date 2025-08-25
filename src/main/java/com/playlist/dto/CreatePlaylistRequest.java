package com.playlist.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record CreatePlaylistRequest(
        @JsonProperty("nombre")       @NotBlank  String name,
        @JsonProperty("descripcion")  @NotBlank String description,
        @JsonProperty("canciones")    @Valid List<CreateSongRequest> songs
) { }
