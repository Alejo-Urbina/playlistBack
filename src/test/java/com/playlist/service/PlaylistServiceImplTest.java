package com.playlist.service;

import com.playlist.model.Playlist;
import com.playlist.model.Song;
import com.playlist.repository.PlaylistRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlaylistServiceImplTest {

    @Mock
    private PlaylistRepository playlistRepository;

    @InjectMocks
    private PlaylistServiceImpl service;

    private Playlist sample;

    @BeforeEach
    void setUp() {
        Song s = Song.builder()
                .title("Shape of You")
                .artist("Ed Sheeran")
                .album("Divide")
                .releaseYear("2017")
                .genre("Pop")
                .build();

        sample = Playlist.builder()
                .name("My Playlist")
                .description("Desc")
                .songs(List.of(s))
                .build();
    }

    @Test
    void createPlaylist_ok_whenNameIsUnique() {
        when(playlistRepository.existsByName("My Playlist")).thenReturn(false);
        when(playlistRepository.save(any(Playlist.class))).thenAnswer(inv -> {
            Playlist p = inv.getArgument(0, Playlist.class);
            p.setId(1L);
            p.getSongs().get(0).setId(1L);
            return p;
        });

        Playlist saved = service.createPlaylist(sample);

        assertNotNull(saved.getId());
        verify(playlistRepository).save(any(Playlist.class));
    }

    @Test
    void createPlaylist_throws_whenNameAlreadyExists() {
        when(playlistRepository.existsByName("My Playlist")).thenReturn(true);

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> service.createPlaylist(sample));

        assertTrue(ex.getMessage().toLowerCase().contains("already"));
        verify(playlistRepository, never()).save(any());
    }

    @Test
    void getAllPlaylists_returnsList() {
        when(playlistRepository.findAll()).thenReturn(List.of(sample));

        var all = service.getAllPlaylists();

        assertEquals(1, all.size());
        verify(playlistRepository).findAll();
    }

    @Test
    void getPlaylistByName_found() {
        when(playlistRepository.findByName("My Playlist")).thenReturn(Optional.of(sample));

        var opt = service.getPlaylistByName("My Playlist");

        assertTrue(opt.isPresent());
        verify(playlistRepository).findByName("My Playlist");
    }

    @Test
    void deletePlaylistByName_ok_whenExists() {
        when(playlistRepository.existsByName("My Playlist")).thenReturn(true);
        doNothing().when(playlistRepository).deleteByName("My Playlist");

        service.deletePlaylistByName("My Playlist");

        verify(playlistRepository).deleteByName("My Playlist");
    }

    @Test
    void deletePlaylistByName_throws_whenNotExists() {
        when(playlistRepository.existsByName("My Playlist")).thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> service.deletePlaylistByName("My Playlist"));

        verify(playlistRepository, never()).deleteByName(anyString());
    }
}
