package com.example.movieticketreservationsystem.dto;

import com.example.movieticketreservationsystem.enums.ReservationStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ReservationResponseDto {
    private Long userId;
    private Long movieId;
    private ReservationStatusEnum status;
    private LocalDateTime createdAt;
    private LocalDateTime approvedAt;
}
