package com.api.moviebooking.model;

public class BookingModel {
    private int id;
    private int movieId;
    private String userName;
    private int seats;
    private String status;

    public BookingModel(int id, int movieId, String userName, int seats, String status) {
        this.id = id;
        this.movieId = movieId;
        this.userName = userName;
        this.seats = seats;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getUserName() {
        return userName;
    }

    public int getSeats() {
        return seats;
    }

    public String getStatus() {
        return status;
    }

}
