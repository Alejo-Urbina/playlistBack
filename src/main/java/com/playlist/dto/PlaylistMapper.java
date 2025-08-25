package com.playlist.dto;

import com.playlist.model.Playlist;
import com.playlist.model.Song;

import java.util.List;

public final class PlaylistMapper {

    private PlaylistMapper() {}

    public static Playlist toEntity(CreatePlaylistRequest req) {
        List<Song> songs = req.songs() == null ? List.of()
                : req.songs().stream()
                .map(s -> Song.builder()
                        .title(s.title())
                        .artist(s.artist())
                        .album(s.album())
                        .releaseYear(s.releaseYear())
                        .genre(s.genre())
                        .build())
                .toList();

        return Playlist.builder()
                .name(req.name())
                .description(req.description())
                .songs(songs)
                .build();
    }

    public static PlaylistResponse toResponse(Playlist p) {
        List<SongResponse> songs = p.getSongs() == null ? List.of()
                : p.getSongs().stream()
                .map(song -> new SongResponse(
                        song.getId(),
                        song.getTitle(),
                        song.getArtist(),
                        song.getAlbum(),
                        song.getReleaseYear(),
                        song.getGenre()))
                .toList();

        return new PlaylistResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                songs
        );
    }
}
