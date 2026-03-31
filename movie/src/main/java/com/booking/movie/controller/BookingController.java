package com.booking.movie.controller;

import com.booking.movie.model.Booking;
import com.booking.movie.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public Booking book(@RequestParam Long showId,
                        @RequestParam int seats) {
        return service.book(showId, seats);
    }

    @PostMapping("/bulk")
    public Booking bulk(@RequestParam Long showId,
                        @RequestParam int seats) {
        return service.bulkBook(showId, seats);
    }

    @PostMapping("/cancel")
    public String cancel(@RequestParam Long showId,
                         @RequestParam int seats) {
        return service.cancel(showId, seats);
    }
}