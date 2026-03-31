package com.booking.movie.service;

import com.booking.movie.model.Show;
import com.booking.movie.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowService {

    private final ShowRepository repo;

    public ShowService(ShowRepository repo) {
        this.repo = repo;
    }

    public Show addShow(Show show) {
        return repo.save(show);
    }

    public List<Show> getShows(String movie, String city) {
        return repo.findByMovieAndCity(movie, city);
    }

    public void deleteShow(Long id) {
        repo.deleteById(id);
    }
}
