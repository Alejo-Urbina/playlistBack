package com.playlist.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.playlist.model.Playlist;
import com.playlist.model.Song;
import com.playlist.security.JwtAuthFilter;
import com.playlist.security.SecurityConfig;
import com.playlist.service.PlaylistService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@WebMvcTest(
        controllers = PlaylistController.class,
        excludeFilters = {
                @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = SecurityConfig.class),
                @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = JwtAuthFilter.class)
        }
)
@AutoConfigureMockMvc(addFilters = false)
@ImportAutoConfiguration(exclude = {
        SecurityAutoConfiguration.class,
        OAuth2ClientAutoConfiguration.class
})
class PlaylistControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private PlaylistService playlistService;

    private static Playlist buildEntity() {
        Song s = Song.builder()
                .id(10L)
                .title("Shape of You")
                .artist("Ed Sheeran")
                .album("Divide")
                .releaseYear("2017")
                .genre("Pop")
                .build();

        return Playlist.builder()
                .id(1L)
                .name("Lista 1")
                .description("Desc")
                .songs(List.of(s))
                .build();
    }

    @Test
    void createPlaylist_returns200_andSpanishJson() throws Exception {
        Mockito.when(playlistService.createPlaylist(any(Playlist.class))).thenReturn(buildEntity());

        String body = """
        {
          "nombre": "Lista 1",
          "descripcion": "Desc",
          "canciones": [
            { "titulo": "Shape of You", "artista": "Ed Sheeran", "album": "Divide", "anno": "2017", "genero": "Pop" }
          ]
        }
        """;

        mockMvc.perform(post("/lists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.nombre", is("Lista 1")))
                .andExpect(jsonPath("$.descripcion", is("Desc")))
                .andExpect(jsonPath("$.canciones", hasSize(1)))
                .andExpect(jsonPath("$.canciones[0].titulo", is("Shape of You")))
                .andExpect(jsonPath("$.canciones[0].artista", is("Ed Sheeran")))
                .andExpect(jsonPath("$.canciones[0].anno", is("2017")))
                .andExpect(jsonPath("$.canciones[0].genero", is("Pop")));
    }

    @Test
    void getAllPlaylists_returns200_andList() throws Exception {
        Mockito.when(playlistService.getAllPlaylists()).thenReturn(List.of(buildEntity()));

        mockMvc.perform(get("/lists"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].nombre", is("Lista 1")));
    }

    @Test
    void getPlaylistByName_found_200() throws Exception {
        Mockito.when(playlistService.getPlaylistByName("Lista 1"))
                .thenReturn(Optional.of(buildEntity()));

        mockMvc.perform(get("/lists/Lista 1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre", is("Lista 1")));
    }

    @Test
    void getPlaylistByName_notFound_404() throws Exception {
        Mockito.when(playlistService.getPlaylistByName("NoExiste"))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/lists/NoExiste"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deletePlaylistByName_returns204() throws Exception {
        mockMvc.perform(delete("/lists/Lista 1"))
                .andExpect(status().isNoContent());

        verify(playlistService).deletePlaylistByName("Lista 1");
    }
}
