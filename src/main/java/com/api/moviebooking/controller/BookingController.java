package com.api.moviebooking.controller;

import com.api.moviebooking.model.BookingModel;
import com.api.moviebooking.service.BookingService;
import com.api.moviebooking.util.JsonUtil;
import com.sun.net.httpserver.HttpExchange;

import javax.print.attribute.standard.PresentationDirection;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class BookingController {

    public static void handle(HttpExchange exhange) throws IOException {

        String method = exhange.getRequestMethod();
        String path = exhange.getRequestURI().getPath();

//        System.out.println(path);
//        String[] arr = path.split("/");
//        for(String a : arr) System.out.println(a);

        if("GET".equals(method) && path.startsWith("/bookings/")) {
            handleGetBooking(exhange, path);
        }
        else if("POST".equals(method) && "/bookings".equals(path)) {
            handleCreateBooking(exhange);
        }
        else if("PUT".equals(method) && path.startsWith("/bookings/")) {
            handleUpdateBooking(exhange, path);
        }
        else if("DELETE".equals(method) && path.startsWith("/bookings/")) {
            handleDeleteBooking(exhange, path);
        }
        else {
            exhange.sendResponseHeaders(404,-1);
        }
    }

    private static void handleGetBooking(HttpExchange exchange, String path) throws IOException {
        // get id
        int bookingId = Integer.parseInt(path.split("/")[2]);

        //get booking details
        BookingModel booking = BookingService.getBookingById(bookingId);
        if(booking == null) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }

        String response = JsonUtil.toJson(booking); // to json
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(200, response.getBytes().length);
        exchange.getResponseBody().write(response.getBytes());
        exchange.close();
    }

    private static void handleCreateBooking(HttpExchange exchange) throws IOException {
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);

        var json = com.google.gson.JsonParser.parseString(body).getAsJsonObject();

        int movieId = json.get("movieId").getAsInt();
        String userName = json.get("userName").getAsString();
        int seats = json.get("seats").getAsInt();

        BookingModel booking = BookingService.createBooking(movieId,userName, seats);
        String response = JsonUtil.toJson(booking); // to json
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(201, response.getBytes().length);
        exchange.getResponseBody().write(response.getBytes());
        exchange.close();
    }

    private static void handleUpdateBooking(HttpExchange exchange, String path) throws IOException{
        int bookingId = Integer.parseInt(path.split("/")[2]);
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        System.out.println(body);
        var json = com.google.gson.JsonParser.parseString(body).getAsJsonObject();

        int movieId = json.get("movieId").getAsInt();
        String userName = json.get("userName").getAsString();
        int seats = json.get("seats").getAsInt();
//        String status = json.get("status").getAsString();

        BookingModel booking = BookingService.updateBooking(bookingId, movieId, userName, seats, "CONFIRMED");
        String response = JsonUtil.toJson(booking);
        System.out.println("hello");
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(201, response.getBytes().length);
        exchange.getResponseBody().write(response.getBytes());
        exchange.close();
    }

    private static void handleDeleteBooking(HttpExchange exchange, String path) throws IOException{
        int bookingId = Integer.parseInt(path.split("/")[2]);

        boolean deleteBooking = BookingService.deleteBooking(bookingId);

        if(!deleteBooking) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }

        String response = """
            {
            "message" : "Booking deleted successfully",
            "bookingId" : %d
            }
        """.formatted(bookingId);

        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(200, response.getBytes().length);
        exchange.getResponseBody().write(response.getBytes());
        exchange.close();
    }
}
