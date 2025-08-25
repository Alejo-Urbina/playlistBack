package com.playlist.service;

import com.playlist.model.Playlist;
import com.playlist.repository.PlaylistRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistServiceImpl implements PlaylistService {

    private final PlaylistRepository playlistRepository;

    public PlaylistServiceImpl(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    @Override
    public Playlist createPlaylist(Playlist playlist) {
        if (playlistRepository.existsByName(playlist.getName())) {
            throw new IllegalArgumentException("Playlist with this name already exists");
        }
        return playlistRepository.save(playlist);
    }

    @Override
    public List<Playlist> getAllPlaylists() {
        return playlistRepository.findAll();
    }

    @Override
    public Optional<Playlist> getPlaylistByName(String name) {
        return playlistRepository.findByName(name);
    }

    @Override
    public void deletePlaylistByName(String name) {
        if (!playlistRepository.existsByName(name)) {
            throw new IllegalArgumentException("Playlist not found");
        }
        playlistRepository.deleteByName(name);
    }
}
