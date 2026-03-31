package com.booking.movie.service;

import com.booking.movie.model.Booking;
import com.booking.movie.model.Show;
import com.booking.movie.repository.ShowRepository;
import com.booking.movie.strategy.OfferStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

    private final ShowRepository repo;
    private final OfferStrategy offer;

    public BookingService(ShowRepository repo, OfferStrategy offer) {
        this.repo = repo;
        this.offer = offer;
    }

    @Transactional
    public synchronized Booking book(Long showId, int seats) {
        Show show = repo.findById(showId).orElseThrow();

        if (show.getAvailableSeats() < seats) {
            throw new RuntimeException("Not enough seats");
        }

        show.setAvailableSeats(show.getAvailableSeats() - seats);
        repo.save(show);

        double amount = offer.apply(200, seats, show.getTime());

        return new Booking(null, seats, amount, show);
    }

    @Transactional
    public synchronized Booking bulkBook(Long showId, int seats) {
        return book(showId, seats);
    }

    @Transactional
    public synchronized String cancel(Long showId, int seats) {
        Show show = repo.findById(showId).orElseThrow();
        show.setAvailableSeats(show.getAvailableSeats() + seats);
        repo.save(show);
        return "Cancelled successfully";
    }
}