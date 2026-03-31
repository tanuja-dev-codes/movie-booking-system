package com.booking.movie.strategy;

import org.springframework.stereotype.Component;

@Component
public class ThirdTicketOffer implements OfferStrategy {
    public double apply(double price, int tickets, String time) {
        if (tickets >= 3) {
            return price * tickets - (price * 0.5);
        }
        return price * tickets;
    }
}
