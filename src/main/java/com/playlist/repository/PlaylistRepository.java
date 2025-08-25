package com.playlist.repository;

import com.playlist.model.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    Optional<Playlist> findByName(String name);
    void deleteByName(String name);
    boolean existsByName(String name);
}
