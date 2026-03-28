package com.example.movieticketreservationsystem.exceptions;

public class ReservationStatusNotPending extends RuntimeException {
    public ReservationStatusNotPending(String message) {
        super(message);

    }
}
