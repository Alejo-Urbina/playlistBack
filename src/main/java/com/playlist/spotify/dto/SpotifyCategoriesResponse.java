package com.playlist.spotify.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
public class SpotifyCategoriesResponse {

    private Categories categories;

    @Getter
    public static class Categories {
        private List<CategoryItem> items;
    }

    @Setter
    @Getter
    public static class CategoryItem {
        private String id;
        private String name;
    }
}