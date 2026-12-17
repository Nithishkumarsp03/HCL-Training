package com.moviebookingsystem.config;

import com.moviebookingsystem.common.enums.BookingStatus;
import com.moviebookingsystem.common.enums.MovieStatus;
import com.moviebookingsystem.common.enums.ShowStatus;
import com.moviebookingsystem.common.enums.UserRole;
import com.moviebookingsystem.model.Booking;
import com.moviebookingsystem.model.Movie;
import com.moviebookingsystem.model.MovieShow;
import com.moviebookingsystem.model.Screen;
import com.moviebookingsystem.model.Theatre;
import com.moviebookingsystem.model.User;
import com.moviebookingsystem.repository.BookingRepository;
import com.moviebookingsystem.repository.MovieRepository;
import com.moviebookingsystem.repository.MovieShowRepository;
import com.moviebookingsystem.repository.ScreenRepository;
import com.moviebookingsystem.repository.TheatreRepository;
import com.moviebookingsystem.repository.UserRepository;
import com.moviebookingsystem.security.PasswordHasher;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final ScreenRepository screenRepository;
    private final MovieShowRepository movieShowRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final PasswordHasher passwordHasher;

    @Bean
    public CommandLineRunner seedSampleData() {
        return args -> {
            if (movieRepository.count() > 0) {
                return;
            }

            Movie inception = movieRepository.save(Movie.builder()
                    .title("Inception")
                    .description("A thief who steals corporate secrets through dream-sharing technology.")
                    .durationMinutes(148)
                    .language("English")
                    .genre("Sci-Fi")
                    .releaseDate(LocalDate.of(2010, 7, 16))
                    .status(MovieStatus.ACTIVE)
                    .build());

            Movie interstellar = movieRepository.save(Movie.builder()
                    .title("Interstellar")
                    .description("A team of explorers travel through a wormhole in space.")
                    .durationMinutes(169)
                    .language("English")
                    .genre("Sci-Fi")
                    .releaseDate(LocalDate.of(2014, 11, 7))
                    .status(MovieStatus.ACTIVE)
                    .build());

            Theatre pvr = theatreRepository.save(Theatre.builder()
                    .name("PVR IMAX")
                    .city("Bengaluru")
                    .address("Forum Mall, Koramangala")
                    .build());

            Screen screen1 = screenRepository.save(Screen.builder()
                    .theatre(pvr)
                    .screenNumber(1)
                    .name("IMAX Screen 1")
                    .build());

            LocalDateTime showStart = LocalDateTime.now().plusDays(1).withHour(18).withMinute(30).withSecond(0).withNano(0);
            MovieShow show1 = movieShowRepository.save(MovieShow.builder()
                    .movie(inception)
                    .screen(screen1)
                    .startTime(showStart)
                    .endTime(showStart.plusMinutes(148))
                    .status(ShowStatus.SCHEDULED)
                    .build());

            LocalDateTime show2Start = showStart.plusHours(3);
            movieShowRepository.save(MovieShow.builder()
                    .movie(interstellar)
                    .screen(screen1)
                    .startTime(show2Start)
                    .endTime(show2Start.plusMinutes(169))
                    .status(ShowStatus.SCHEDULED)
                    .build());

            User demoUser = userRepository.save(User.builder()
                    .email("demo@moviebookingsystem.local")
                    .passwordHash(passwordHasher.hash("demo123"))
                    .fullName("Demo Customer")
                    .role(UserRole.CUSTOMER)
                    .build());

            bookingRepository.save(Booking.builder()
                    .bookingReference("BK-DEMO0001")
                    .user(demoUser)
                    .movieShow(show1)
                    .totalAmount(new BigDecimal("450.00"))
                    .status(BookingStatus.CONFIRMED)
                    .build());
        };
    }
}
