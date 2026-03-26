package org.nawaz.bookmyshowproj.repository;

import org.nawaz.bookmyshowproj.entity.Seat;
import org.nawaz.bookmyshowproj.entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByScreenIdTheaterRepository(Long cityId);



}
