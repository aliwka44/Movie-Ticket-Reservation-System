package com.example.movieticketreservationsystem.exceptions;

public class UserNotAdmin extends RuntimeException {
    public UserNotAdmin(String message) {
        super(message);
    }
}
