package com.example.movieticketreservationsystem.entity;

import com.example.movieticketreservationsystem.enums.ReservationStatusEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name="reservations")
@Entity
public class ReservationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="id")
    private Long id;
    @Column(name ="user_id")
    private Long userId;
    @Column(name ="movie_id")
    private Long movieId;
    @Enumerated(EnumType.STRING)
    @Column(name ="status")
    private ReservationStatusEnum status;
    @Column(name ="created_at")
    private LocalDateTime createdAt;
    @Column(name ="approved_at")
    private LocalDateTime approvedAt;
}
