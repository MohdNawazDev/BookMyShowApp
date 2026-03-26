package org.nawaz.bookmyshowproj.service;

import lombok.AllArgsConstructor;
import org.nawaz.bookmyshowproj.DTO.ScreenRequest;
import org.nawaz.bookmyshowproj.entity.Screen;
import org.nawaz.bookmyshowproj.repository.ScreenRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final TheaterService theaterService;

    public Screen addScreen(ScreenRequest request)
    {
        Screen screen = Screen.builder()
                .name(request.getName())
                .totalSeats(request.getTotalSeats())
                .build();

        return screenRepository.save(screen);
    }


    public List<Screen> getAllScreen()
    {
        return screenRepository.findAll();
    }

    public Screen getScreenById(Long id)
    {
        return screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not exist for a given id" + id));
    }

    public List<Screen> getScreenByTheater(Long theaterId)
    {
        return screenRepository.findTheaterById(theaterId);
    }
}
