package com.booking.movie.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int seats;
    private double amount;

    @ManyToOne
    private Show show;

    public Booking(Long id, int seats, double amount, Show show) {
        this.id = id;
        this.seats = seats;
    }
}
