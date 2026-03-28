package com.example.movieticketreservationsystem.mapper;

import com.example.movieticketreservationsystem.dto.ReservationRequestDto;
import com.example.movieticketreservationsystem.dto.ReservationResponseDto;
import com.example.movieticketreservationsystem.entity.ReservationEntity;

public class ReservationMapper {
    public static ReservationEntity mapToReservationEntity(ReservationRequestDto reservationRequestDto) {
        var reservationEntity = new ReservationEntity();
        reservationEntity.setUserId(reservationRequestDto.getUserId());
        reservationEntity.setMovieId(reservationRequestDto.getMovieId());
        return reservationEntity;
    }
    public static ReservationResponseDto mapToReservationResponseDto(ReservationEntity reservationEntity) {
        var reservationResponseDto = new ReservationResponseDto();
        reservationResponseDto.setUserId(reservationEntity.getUserId());
        reservationResponseDto.setMovieId(reservationEntity.getMovieId());
        reservationResponseDto.setStatus(reservationEntity.getStatus());
        reservationResponseDto.setCreatedAt(reservationEntity.getCreatedAt());
        reservationResponseDto.setApprovedAt(reservationEntity.getApprovedAt());
        return reservationResponseDto;
    }
}
