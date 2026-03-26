package org.nawaz.bookmyshowproj.service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.nawaz.bookmyshowproj.DTO.CityRequest;
import org.nawaz.bookmyshowproj.entity.City;
import org.nawaz.bookmyshowproj.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CityService {

    private final CityRepository cityRepository;

    private City addCity(CityRequest cityRequest)
    {
        City city = City.builder()
                .name(cityRequest.getName())
                .state(cityRequest.getState())
                .build();

        return cityRepository.save(city);
    }

    public List<City> getAllCities()
    {
        return cityRepository.findAll();
    }

    public City getCityById(Long id)
    {
        return cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City is not exist with given id" + id));
    }


}
