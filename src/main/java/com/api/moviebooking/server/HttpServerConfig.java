package com.api.moviebooking.server;

import com.api.moviebooking.controller.BookingController;
import com.api.moviebooking.controller.MovieController;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class HttpServerConfig {

    public static void startServer() {
        try {
            // starts HTTP server
            HttpServer server = HttpServer.create(new InetSocketAddress(8080),0);

            // test point - temporary
            // maps endpoint
            server.createContext("/", exchange -> {
                String response = "{\"status\":\"UP\"}";
                exchange.getResponseHeaders().add("Content-Type","application/json"); // exchange -> request + response
                exchange.sendResponseHeaders(200, response.length()); // sendResponseHeaders -> HTTP status
                exchange.getResponseBody().write(response.getBytes()); // getResponseBody -> response body
                exchange.close();
            });

            // /movie route
            server.createContext("/movies", MovieController::handle); // java reference

            server.createContext("/bookings", BookingController::handle);

            server.start();
            System.out.println("Server started at http://localhost:8080");
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
