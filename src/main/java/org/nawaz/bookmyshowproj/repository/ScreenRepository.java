package org.nawaz.bookmyshowproj.repository;

import org.nawaz.bookmyshowproj.entity.Screen;
import org.nawaz.bookmyshowproj.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen, Long> {

    List<Screen> findTheaterById(Long theaterId);

}
