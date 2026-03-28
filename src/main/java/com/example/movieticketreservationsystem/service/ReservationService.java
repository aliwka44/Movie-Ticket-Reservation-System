package com.example.movieticketreservationsystem.service;

import com.example.movieticketreservationsystem.Repository.MovieRepository;
import com.example.movieticketreservationsystem.Repository.ReservationRepository;
import com.example.movieticketreservationsystem.Repository.UserRepository;
import com.example.movieticketreservationsystem.dto.ReservationRequestDto;
import com.example.movieticketreservationsystem.dto.ReservationResponseDto;
import com.example.movieticketreservationsystem.entity.MovieEntity;
import com.example.movieticketreservationsystem.entity.ReservationEntity;
import com.example.movieticketreservationsystem.entity.UserEntity;
import com.example.movieticketreservationsystem.enums.ReservationStatusEnum;
import com.example.movieticketreservationsystem.enums.RoleEnum;
import com.example.movieticketreservationsystem.exceptions.*;
import com.example.movieticketreservationsystem.mapper.ReservationMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public ReservationResponseDto createReservation(ReservationRequestDto reservationRequestDto) {
        var user = fetchUserIfExist(reservationRequestDto.getUserId());
        checkUserActive(user);

        var movie = fetchMovieIfExist(reservationRequestDto.getMovieId());
        checkMovieAvailability(movie);

        ReservationEntity reservationEntity = ReservationMapper.mapToReservationEntity(reservationRequestDto);
        reservationEntity.setStatus(ReservationStatusEnum.PENDING);
        reservationEntity.setCreatedAt(LocalDateTime.now());
        reservationRepository.save(reservationEntity);
        return ReservationMapper.mapToReservationResponseDto(reservationEntity);
    }

    @Transactional
    public ReservationResponseDto approveReservation(Long reservationId, Long userId) {
        var user = fetchUserIfExist(userId);
        checkAdmin(user);
        var reservation = fetchReservationIfExist(reservationId);
        checkReservationPending(reservation);
        var movie = fetchMovieIfExist(reservation.getMovieId());
        checkMovieAvailability(movie);

        reservation.setStatus(ReservationStatusEnum.APPROVED);
        reservation.setApprovedAt(LocalDateTime.now());
        movie.setAvailableSeats(movie.getAvailableSeats() - 1);
        movieRepository.save(movie);
        return ReservationMapper.mapToReservationResponseDto(reservation);
    }

    private UserEntity fetchUserIfExist(Long userId) {
        var userEntity = userRepository.findById(userId);
        if (userEntity.isEmpty()) {
            throw new UserNotFound("User Not Found");
        }
        return userEntity.get();
    }

    private void checkUserActive(UserEntity userEntity) {
        if (!userEntity.isActive()) {
            throw new UserNotActive("User Not Active");
        }
    }

    private void checkAdmin(UserEntity userEntity) {
        if (userEntity.getRole() != RoleEnum.ADMIN) {
            throw new UserNotAdmin("User Not Admin");
        }
    }

    private MovieEntity fetchMovieIfExist(Long movieId) {
        var movieEntity = movieRepository.findById(movieId);
        if (movieEntity.isEmpty()) {
            throw new MovieNotFound("Movie Not Found");
        }
        return movieEntity.get();
    }

    private void checkMovieAvailability(MovieEntity movieEntity) {
        if (movieEntity.getAvailableSeats() <= 0) {
            throw new AvailableNotSeats("No Available Seats");
        }
    }

    private ReservationEntity fetchReservationIfExist(Long reservationId) {
        var reservationEntity = reservationRepository.findById(reservationId);
        if (reservationEntity.isEmpty()) {
            throw new ReservationNotFound("Reservation Not Found");
        }
        return reservationEntity.get();
    }

    private void checkReservationPending(ReservationEntity reservationEntity) {
        if (reservationEntity.getStatus() != ReservationStatusEnum.PENDING) {
            throw new ReservationStatusNotPending("Reservation Status Not Pending");
        }
    }

}
