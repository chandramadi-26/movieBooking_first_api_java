package com.api.moviebooking.service;

import com.api.moviebooking.model.BookingModel;

import java.awt.print.Book;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class BookingService {

    private static final Map<Integer, BookingModel> bookings = new HashMap<>();
    private static final AtomicInteger idCounter = new AtomicInteger(1);

    public static BookingModel createBooking(int movieId, String userName, int seats) {
        BookingModel booking = new BookingModel(
                idCounter.getAndIncrement(),
                movieId,
                userName,
                seats,
                "CONFIRMED"
        );

        bookings.put(booking.getId(), booking);
        return booking;
    }

    public static BookingModel getBookingById(int id) {
        return bookings.get(id);
    }

    public static BookingModel updateBooking(int id, int movieId, String userName, int seats, String status) {
        BookingModel booking = getBookingById(id);

        if(booking==null) return null;
        BookingModel updateBooking = new BookingModel(id, movieId, userName, seats, status);
        bookings.put(id, updateBooking);

        return updateBooking;
    }

    public static boolean deleteBooking(int id) {
        BookingModel booking = getBookingById(id);
        if(booking==null) return false;

        bookings.remove(id);
        return true;
    }
}
