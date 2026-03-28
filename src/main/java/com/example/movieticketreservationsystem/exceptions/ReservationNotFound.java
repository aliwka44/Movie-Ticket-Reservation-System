package com.example.movieticketreservationsystem.exceptions;

public class ReservationNotFound extends RuntimeException{
    public ReservationNotFound(String message) {
        super(message);
    }
}
