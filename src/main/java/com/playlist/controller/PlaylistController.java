package com.playlist.controller;

import com.playlist.dto.CreatePlaylistRequest;
import com.playlist.dto.PlaylistMapper;
import com.playlist.dto.PlaylistResponse;
import com.playlist.model.Playlist;
import com.playlist.service.PlaylistService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/lists")
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @PostMapping
    public ResponseEntity<PlaylistResponse> createPlaylist(@Valid @RequestBody CreatePlaylistRequest request) {
        Playlist toSave = PlaylistMapper.toEntity(request);
        Playlist created = playlistService.createPlaylist(toSave);
        return ResponseEntity.ok(PlaylistMapper.toResponse(created));
    }

    @GetMapping
    public ResponseEntity<List<PlaylistResponse>> getAllPlaylists() {
        var responses = playlistService.getAllPlaylists()
                .stream()
                .map(PlaylistMapper::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{name}")
    public ResponseEntity<PlaylistResponse> getPlaylistByName(@PathVariable String name) {
        return playlistService.getPlaylistByName(name)
                .map(PlaylistMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deletePlaylistByName(@PathVariable String name) {
        playlistService.deletePlaylistByName(name);
        return ResponseEntity.noContent().build();
    }
}
