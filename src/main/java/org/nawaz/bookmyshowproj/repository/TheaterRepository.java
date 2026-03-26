package org.nawaz.bookmyshowproj.repository;

import org.nawaz.bookmyshowproj.entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater, Long> {

    List<Theater> findCityById(Long cityId);



}
