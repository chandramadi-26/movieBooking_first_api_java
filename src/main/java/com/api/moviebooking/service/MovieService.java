package com.api.moviebooking.service;

import com.api.moviebooking.model.MovieModel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class MovieService {

    private static final List<MovieModel> movies = new ArrayList<>();
    private static final AtomicInteger idCounter = new AtomicInteger(1);

    public static List<MovieModel> getAllMovies() {
        return movies;
    }

    public static MovieModel addMovie(String title, String genre, int durationMinutes) {
        MovieModel movie = new MovieModel(
                idCounter.getAndIncrement(),
                title,
                genre,
                durationMinutes
        );
        movies.add(movie);
        return movie;
    }

    public static MovieModel getMovieById(int id) {

        for(int i = 0; i<movies.size(); i++) {
            MovieModel m = movies.get(i);
            if(m.getId() == id) {
                return m;
            }
        }

        return null;
    }

    public static MovieModel updateMovie(int id, String title, String genre, int durationMinutes) {
        MovieModel movie = getMovieById(id);

        if(movie==null) return null;

        movies.remove(movie);
        MovieModel updatedMovie = new MovieModel(id, title, genre, durationMinutes);
        movies.add(updatedMovie);
        return updatedMovie;
    }

    public static boolean deleteMovie(int id) {
        Iterator<MovieModel> iterator = movies.iterator();
        while (iterator.hasNext()) {
            if(iterator.next().getId()==id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }
}
