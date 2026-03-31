package com.booking.movie.repository;

import com.booking.movie.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByMovieAndCity(String movie, String city);
}