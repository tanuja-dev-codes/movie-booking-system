package com.booking.movie.strategy;

import org.springframework.stereotype.Component;

@Component
public class AfternoonOffer implements OfferStrategy {
    public double apply(double price, int tickets, String time) {
        if (time.compareTo("12:00") >= 0 && time.compareTo("16:00") <= 0) {
            return price * tickets * 0.8;
        }
        return price * tickets;
    }
}
