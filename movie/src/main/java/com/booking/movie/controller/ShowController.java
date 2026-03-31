package com.booking.movie.controller;

import com.booking.movie.model.Show;
import com.booking.movie.service.ShowService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shows")
public class ShowController {

    private final ShowService service;

    public ShowController(ShowService service) {
        this.service = service;
    }

    @PostMapping
    public Show addShow(@RequestBody Show show) {
        return service.addShow(show);
    }

    @GetMapping
    public List<Show> getShows(@RequestParam String movie,
                               @RequestParam String city) {
        return service.getShows(movie, city);
    }
}
