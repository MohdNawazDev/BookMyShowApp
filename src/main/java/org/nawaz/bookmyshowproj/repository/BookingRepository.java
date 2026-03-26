package org.nawaz.bookmyshowproj.repository;

import jakarta.persistence.PrePersist;
import org.nawaz.bookmyshowproj.entity.Booking;
import org.nawaz.bookmyshowproj.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);
    List<Booking> findByShowId(Long showId);

    //if I want to write my own query -- find all seat Ids that are already booked for given show
    @Query("SELECT s.id FROM Booking b JOIN b.seat s WHERE b.show.id=:showId AND b.status='CONFIRMED'")
    List<Long> findBookedSeatIdsByShowIds(@Param("showId") Long showId);
}


//WE ARE MAKING DTO WE WILL NOT TOUCH ENTITY