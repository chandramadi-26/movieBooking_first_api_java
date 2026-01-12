package com.api.moviebooking.controller;

import com.api.moviebooking.model.MovieModel;
import com.api.moviebooking.service.MovieService;
import com.api.moviebooking.util.JsonUtil;
import com.google.gson.JsonObject;
import com.sun.net.httpserver.HttpExchange;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class MovieController {

    public static void handle(HttpExchange exchange) throws IOException {

        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        if("GET".equals(method) && "/movies".equals(path)) {
            handleGetMovies(exchange);
        }
        else if("POST".equals(method) && "/movies".equals(path)) {
            handleAddMovie(exchange);
        }
        else if("PUT".equals(method) && path.startsWith("/movies/")) {
            handleUpdateMovie(exchange, path);
        }
        else if("DELETE".equals(method) && path.startsWith("/movies/")) {
            handleDeleteMovie(exchange, path);
        }
        else{
            exchange.sendResponseHeaders(405,-1);
        }
    }

    private static void handleGetMovies(HttpExchange exchange) throws IOException {
        String response = JsonUtil.toJson(MovieService.getAllMovies());

        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(200, response.getBytes().length);
        exchange.getResponseBody().write(response.getBytes());
        exchange.close();
    }

    private static void handleAddMovie(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);

        JsonObject json = com.google.gson.JsonParser.parseString(body).getAsJsonObject();
        String title = json.get("title").getAsString();
        String genre = json.get("genre").getAsString();
        int duration = json.get("durationMinutes").getAsInt();

        var movie = MovieService.addMovie(title,genre,duration);
        String response = JsonUtil.toJson(movie);

        exchange.getResponseHeaders().add("Content-Type","application/json");
        exchange.sendResponseHeaders(201, response.getBytes().length);
        exchange.getResponseBody().write(response.getBytes());
        exchange.close();
    }

    private static void handleUpdateMovie(HttpExchange exchange, String path) throws IOException {
        int movieId = Integer.parseInt(path.split("/")[2]);

        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        var json = com.google.gson.JsonParser.parseString(body).getAsJsonObject();

        String title = json.get("title").getAsString();
        String genre = json.get("genre").getAsString();
        int duration = json.get("durationMinutes").getAsInt();

        MovieModel updateMovie = MovieService.updateMovie(movieId, title, genre, duration);

        if(updateMovie==null) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }

        String response = JsonUtil.toJson(updateMovie);
        exchange.getResponseHeaders().add("Content-Type","application/json");
        exchange.sendResponseHeaders(200, response.getBytes().length);
        exchange.getResponseBody().write(response.getBytes());
        exchange.close();
    }

    private static void handleDeleteMovie(HttpExchange exchange, String path) throws IOException {
        int movieId = Integer.parseInt(path.split("/")[2]);

        boolean deleted = MovieService.deleteMovie(movieId);
        if(!deleted) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }

        String response = """
                {
                "message" : "Movie Deleted Successfully",
                "movieId" : %d
                }
                """.formatted(movieId);

        exchange.getResponseHeaders().add("Content-Type","application/json"); // exchange -> request + response
        exchange.sendResponseHeaders(200, response.getBytes().length); // sendResponseHeaders -> HTTP status
        exchange.getResponseBody().write(response.getBytes()); // getResponseBody -> response body
        exchange.close();
    }
}
