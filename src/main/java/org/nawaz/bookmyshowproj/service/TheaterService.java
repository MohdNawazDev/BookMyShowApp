package org.nawaz.bookmyshowproj.service;

import lombok.AllArgsConstructor;
import org.nawaz.bookmyshowproj.DTO.TheaterRequest;
import org.nawaz.bookmyshowproj.entity.City;
import org.nawaz.bookmyshowproj.entity.Theater;
import org.nawaz.bookmyshowproj.repository.CityRepository;
import org.nawaz.bookmyshowproj.repository.TheaterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TheaterService {

    //bcz city and theater have a relationship
    private final TheaterRepository theaterRepository;
    private final CityService cityService;


    //have to add theater in a city
    public Theater addTheater(TheaterRequest request)
    {
        City city = cityService.getCityById(request.getCityId());
        Theater theater = Theater.builder()
                .name(request.getName())
                .address(request.getAddress())
                .city(city)
                .build();

        return theaterRepository.save(theater);
    }

    public List<Theater> findAllTheater()
    {
        return theaterRepository.findAll();
    }

    public Theater findTheaterById(Long id)
    {
        return theaterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theater is Not exist for a given id " + id));
    }

    public List<Theater> getTheaterByCity(Long cityId)
    {
        return theaterRepository.findCityById(cityId);
    }




}
