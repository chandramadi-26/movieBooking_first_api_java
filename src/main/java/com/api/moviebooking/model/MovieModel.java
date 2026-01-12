package com.api.moviebooking.model;

public class MovieModel {
    private int id;
    private String title;
    private String genre;
    private final int durationMinutes;

    public MovieModel(int id, String title, String genre, int durationMinutes) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}
