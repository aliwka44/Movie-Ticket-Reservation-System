package com.example.movieticketreservationsystem.exceptions;

public class AvailableNotSeats extends RuntimeException {
    public  AvailableNotSeats(String message) {
        super(message);
    }

}
