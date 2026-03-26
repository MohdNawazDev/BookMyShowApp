package org.nawaz.bookmyshowproj.repository;

import org.nawaz.bookmyshowproj.entity.City;
import org.nawaz.bookmyshowproj.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Long> {

    List<Movie> findByCity(String genre);
    List<Movie> findByLanguage(String language);
    List<Movie> findByTitleContainingIgnoreCase(String title);
}
