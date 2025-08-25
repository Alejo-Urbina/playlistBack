package com.playlist.controller;

import com.playlist.service.SpotifyService;
import com.playlist.spotify.dto.GenresResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/spotify")
public class SpotifyController {

    private final SpotifyService spotifyService;

    public SpotifyController(SpotifyService spotifyService) {
        this.spotifyService = spotifyService;
    }

    @GetMapping("/generos")
    public ResponseEntity<GenresResponse> getGenres() {
        var generos = spotifyService.getAvailableGenres();
        return ResponseEntity.ok(new GenresResponse(generos));
    }
}
