package com.booking.movie.strategy;

public interface OfferStrategy {
    double apply(double price, int tickets, String time);
}
