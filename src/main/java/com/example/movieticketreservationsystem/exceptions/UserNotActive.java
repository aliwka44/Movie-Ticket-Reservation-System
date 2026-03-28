package com.example.movieticketreservationsystem.exceptions;

public class UserNotActive extends RuntimeException {
    public UserNotActive(String message) {
        super(message);
    }
}
