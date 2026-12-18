package com.moviebookingsystem.repository;

import com.moviebookingsystem.model.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {
    List<ShowSeat> findByMovieShowId(Long showId);
}
