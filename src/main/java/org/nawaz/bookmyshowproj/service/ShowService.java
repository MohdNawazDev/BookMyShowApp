package org.nawaz.bookmyshowproj.service;

import lombok.AllArgsConstructor;
import org.nawaz.bookmyshowproj.DTO.ShowRequest;
import org.nawaz.bookmyshowproj.entity.Movie;
import org.nawaz.bookmyshowproj.entity.Screen;
import org.nawaz.bookmyshowproj.entity.Show;
import org.nawaz.bookmyshowproj.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieService movieService;
    private final ScreenService screenService;

    public Show addShow(ShowRequest request)
    {
        Movie movie = movieService.getMovieById(request.getMovieId());
        Screen screen = screenService.getScreenById(request.getScreenId());

        Show show = Show.builder()
                .name(request.getName()).movie(movie).screen(screen).showDate(request.getShowDate())
                .startTime(request.getStartTime()).endTime(request.getEndTime()).price(request.getTicketPrice()).build();

        return showRepository.save(show);
    }

    public List<Show> getAllShow()
    {
        return showRepository.findAll();
    }

    public Show getShowById(Long id)
    {
        return showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show is not exist for given id" + id));
    }

    public List<Show> getShowByMovie(Long movieId)
    {
        return showRepository.findByMovieId(movieId);
    }

    public List<Show> getShowByMovieAndDate(Long screenId, LocalDate date)
    {
        return showRepository.findByMovieIdAndShowDate(screenId, date);
    }

    public List<Show> getShowByScreen(Long screenId)
    {
        return showRepository.findByScreenId(screenId);
    }

}
