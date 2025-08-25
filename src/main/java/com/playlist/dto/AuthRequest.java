package com.playlist.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AuthRequest(
        @JsonProperty("usuario")String username,
        @JsonProperty("contraseña")String password) {

}