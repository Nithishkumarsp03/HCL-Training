package com.moviebookingsystem.config;

import com.moviebookingsystem.common.enums.BookingStatus;
import com.moviebookingsystem.common.enums.MovieStatus;
import com.moviebookingsystem.common.enums.PaymentStatus;
import com.moviebookingsystem.common.enums.SeatType;
import com.moviebookingsystem.common.enums.ShowSeatStatus;
import com.moviebookingsystem.common.enums.ShowStatus;
import com.moviebookingsystem.common.enums.UserRole;
import com.moviebookingsystem.model.Booking;
import com.moviebookingsystem.model.BookingSeat;
import com.moviebookingsystem.model.Movie;
import com.moviebookingsystem.model.MovieShow;
import com.moviebookingsystem.model.Payment;
import com.moviebookingsystem.model.Screen;
import com.moviebookingsystem.model.Seat;
import com.moviebookingsystem.model.ShowSeat;
import com.moviebookingsystem.model.Theatre;
import com.moviebookingsystem.model.User;
import com.moviebookingsystem.repository.BookingRepository;
import com.moviebookingsystem.repository.BookingSeatRepository;
import com.moviebookingsystem.repository.MovieRepository;
import com.moviebookingsystem.repository.MovieShowRepository;
import com.moviebookingsystem.repository.PaymentRepository;
import com.moviebookingsystem.repository.ScreenRepository;
import com.moviebookingsystem.repository.SeatRepository;
import com.moviebookingsystem.repository.ShowSeatRepository;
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
import java.util.ArrayList;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private static final int SEED_COUNT = 20;

    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;
    private final MovieShowRepository movieShowRepository;
    private final ShowSeatRepository showSeatRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final PaymentRepository paymentRepository;
    private final PasswordHasher passwordHasher;

    @Bean
    public CommandLineRunner seedSampleData() {
        return args -> {
            if (movieRepository.count() > 0) {
                return;
            }

            List<Movie> movies = seedMovies();
            List<Theatre> theatres = seedTheatres();
            List<Screen> screens = seedScreens(theatres);
            List<Seat> seats = seedSeats(screens);
            List<MovieShow> shows = seedShows(movies, screens);
            List<ShowSeat> showSeats = seedShowSeats(shows, seats);
            List<User> users = seedUsers();
            List<Booking> bookings = seedBookings(users, shows);
            seedBookingSeats(bookings, showSeats);
            seedPayments(bookings);
        };
    }

    private List<Movie> seedMovies() {
        String[][] specs = {
                {"Inception", "A thief steals corporate secrets through dream-sharing technology.", "148", "English", "Sci-Fi", "2010-07-16", "ACTIVE"},
                {"Interstellar", "Explorers travel through a wormhole to ensure humanity's survival.", "169", "English", "Sci-Fi", "2014-11-07", "ACTIVE"},
                {"The Dark Knight", "Batman faces the chaotic mastermind known as the Joker.", "152", "English", "Action", "2008-07-18", "ACTIVE"},
                {"Dune: Part Two", "Paul Atreides unites with the Fremen on Arrakis.", "166", "English", "Sci-Fi", "2024-03-01", "ACTIVE"},
                {"3 Idiots", "Two friends search for their lost college companion.", "170", "Hindi", "Comedy", "2009-12-25", "ACTIVE"},
                {"RRR", "A fictional tale of two legendary Indian revolutionaries.", "187", "Telugu", "Action", "2022-03-25", "ACTIVE"},
                {"Vikram", "A special investigator uncovers a masked syndicate.", "175", "Tamil", "Thriller", "2022-06-03", "ACTIVE"},
                {"Kantara", "A clash between tradition, nature, and modern greed.", "148", "Kannada", "Drama", "2022-09-30", "ACTIVE"},
                {"Spider-Man: Across the Spider-Verse", "Miles Morales journeys across the multiverse.", "140", "English", "Animation", "2023-06-02", "ACTIVE"},
                {"Oppenheimer", "The story of J. Robert Oppenheimer and the atomic bomb.", "180", "English", "Biography", "2023-07-21", "ACTIVE"},
                {"Parasite", "Greed and class discrimination threaten a symbiotic relationship.", "132", "Korean", "Thriller", "2019-05-30", "ACTIVE"},
                {"Spirited Away", "A young girl wanders into a world ruled by spirits.", "125", "Japanese", "Animation", "2001-07-20", "ACTIVE"},
                {"Avengers: Endgame", "The remaining Avengers assemble for one final stand.", "181", "English", "Action", "2019-04-26", "ACTIVE"},
                {"Dangal", "A former wrestler trains his daughters to become champions.", "161", "Hindi", "Drama", "2016-12-23", "ACTIVE"},
                {"Drishyam", "A man protects his family after an unexpected crime.", "160", "Malayalam", "Thriller", "2013-12-19", "ACTIVE"},
                {"Everything Everywhere All at Once", "An unlikely hero fights across infinite universes.", "139", "English", "Sci-Fi", "2022-03-25", "ACTIVE"},
                {"Top Gun: Maverick", "Maverick trains a new generation of fighter pilots.", "130", "English", "Action", "2022-05-27", "ACTIVE"},
                {"John Wick: Chapter 4", "John Wick uncovers a path to defeating the High Table.", "169", "English", "Action", "2023-03-24", "ACTIVE"},
                {"The Prestige", "Two rival stage magicians engage in deadly competition.", "130", "English", "Mystery", "2006-10-20", "INACTIVE"},
                {"Memento", "A man with short-term memory loss hunts his wife's killer.", "113", "English", "Mystery", "2000-10-11", "INACTIVE"}
        };

        List<Movie> movies = new ArrayList<>(SEED_COUNT);
        for (int i = 0; i < specs.length; i++) {
            String[] s = specs[i];
            movies.add(Movie.builder()
                    .title(s[0])
                    .description(s[1])
                    .durationMinutes(Integer.parseInt(s[2]))
                    .language(s[3])
                    .genre(s[4])
                    .releaseDate(LocalDate.parse(s[5]))
                    .posterUrl("https://example.com/posters/movie-" + (i + 1) + ".jpg")
                    .status(MovieStatus.valueOf(s[6]))
                    .build());
        }
        return movieRepository.saveAll(movies);
    }

    private List<Theatre> seedTheatres() {
        String[][] specs = {
                {"PVR IMAX", "Bengaluru", "Forum Mall, Koramangala"},
                {"INOX Garuda", "Bengaluru", "Garuda Mall, Magrath Road"},
                {"Cinepolis Orion", "Bengaluru", "Orion Mall, Rajajinagar"},
                {"PVR Phoenix", "Bengaluru", "Phoenix Marketcity, Whitefield"},
                {"PVR Icon", "Mumbai", "Infiniti Mall, Andheri West"},
                {"INOX Nariman Point", "Mumbai", "CR2 Mall, Nariman Point"},
                {"Cinepolis Viviana", "Mumbai", "Viviana Mall, Thane"},
                {"PVR Director's Cut", "Delhi", "Ambience Mall, Vasant Kunj"},
                {"INOX Nehru Place", "Delhi", "Epicuria Mall, Nehru Place"},
                {"PVR Select Citywalk", "Delhi", "Saket District Centre"},
                {"AMB Cinemas", "Hyderabad", "Gachibowli Road, Kondapur"},
                {"Prasads Multiplex", "Hyderabad", "Necklace Road, Khairatabad"},
                {"PVR Next Galleria", "Hyderabad", "Panjagutta Cross Roads"},
                {"Sathyam Cinemas", "Chennai", "Royapettah High Road"},
                {"PVR Palazzo", "Chennai", "Forum Vijaya Mall, Vadapalani"},
                {"INOX Marina", "Chennai", "Marina Mall, Egattur"},
                {"PVR Pavillion", "Pune", "Senapati Bapat Road"},
                {"Cinepolis Seasons", "Pune", "Seasons Mall, Magarpatta"},
                {"INOX South City", "Kolkata", "South City Mall, Jadavpur"},
                {"PVR Diamond Plaza", "Kolkata", "Jessore Road, Nagerbazar"}
        };

        List<Theatre> theatres = new ArrayList<>(SEED_COUNT);
        for (String[] s : specs) {
            theatres.add(Theatre.builder()
                    .name(s[0])
                    .city(s[1])
                    .address(s[2])
                    .build());
        }
        return theatreRepository.saveAll(theatres);
    }

    private List<Screen> seedScreens(List<Theatre> theatres) {
        List<Screen> screens = new ArrayList<>(SEED_COUNT);
        for (int i = 0; i < SEED_COUNT; i++) {
            Theatre theatre = theatres.get(i % theatres.size());
            int screenNumber = (i / theatres.size()) + 1;
            String label = (i == 0) ? "IMAX Screen 1" : "Audi " + (i + 1) + (i % 3 == 0 ? " IMAX" : " Dolby");
            screens.add(Screen.builder()
                    .theatre(theatre)
                    .screenNumber(screenNumber)
                    .name(label)
                    .build());
        }
        return screenRepository.saveAll(screens);
    }

    private List<Seat> seedSeats(List<Screen> screens) {
        SeatType[] types = SeatType.values();
        String[] rows = {"A", "B", "C", "D"};
        List<Seat> seats = new ArrayList<>(SEED_COUNT);
        for (int i = 0; i < SEED_COUNT; i++) {
            Screen screen = screens.get(i % screens.size());
            String rowLabel = rows[(i / 5) % rows.length];
            int seatNumber = (i % 5) + 1;
            seats.add(Seat.builder()
                    .screen(screen)
                    .rowLabel(rowLabel)
                    .seatNumber(seatNumber)
                    .type(types[i % types.length])
                    .build());
        }
        return seatRepository.saveAll(seats);
    }

    private List<MovieShow> seedShows(List<Movie> movies, List<Screen> screens) {
        LocalDateTime baseStart = LocalDateTime.now().plusDays(1).withHour(18).withMinute(30).withSecond(0).withNano(0);
        List<MovieShow> shows = new ArrayList<>(SEED_COUNT);
        for (int i = 0; i < SEED_COUNT; i++) {
            Movie movie = movies.get(i % movies.size());
            Screen screen = screens.get(i % screens.size());
            LocalDateTime start = baseStart.plusHours(i * 3L);
            ShowStatus status = (i == 19) ? ShowStatus.CANCELLED : ShowStatus.SCHEDULED;
            shows.add(MovieShow.builder()
                    .movie(movie)
                    .screen(screen)
                    .startTime(start)
                    .endTime(start.plusMinutes(movie.getDurationMinutes()))
                    .status(status)
                    .build());
        }
        return movieShowRepository.saveAll(shows);
    }

    private List<ShowSeat> seedShowSeats(List<MovieShow> shows, List<Seat> seats) {
        List<ShowSeat> showSeats = new ArrayList<>(SEED_COUNT);
        for (int i = 0; i < SEED_COUNT; i++) {
            MovieShow show = shows.get(i % shows.size());
            Seat seat = seats.get(i % seats.size());
            BigDecimal price = switch (seat.getType()) {
                case RECLINER -> new BigDecimal("650.00");
                case PREMIUM -> new BigDecimal("450.00");
                case REGULAR -> new BigDecimal("250.00");
            };
            ShowSeatStatus status = (i < 10)
                    ? ShowSeatStatus.BOOKED
                    : (i < 14 ? ShowSeatStatus.HELD : ShowSeatStatus.AVAILABLE);
            showSeats.add(ShowSeat.builder()
                    .movieShow(show)
                    .seat(seat)
                    .price(price)
                    .status(status)
                    .holdExpiresAt(status == ShowSeatStatus.HELD ? LocalDateTime.now().plusMinutes(10) : null)
                    .build());
        }
        return showSeatRepository.saveAll(showSeats);
    }

    private List<User> seedUsers() {
        List<User> users = new ArrayList<>(SEED_COUNT);
        String defaultHash = passwordHasher.hash("demo123");

        users.add(User.builder()
                .email("demo@moviebookingsystem.local")
                .passwordHash(defaultHash)
                .fullName("Demo Customer")
                .role(UserRole.CUSTOMER)
                .build());
        users.add(User.builder()
                .email("admin@moviebookingsystem.local")
                .passwordHash(passwordHasher.hash("admin123"))
                .fullName("System Admin")
                .role(UserRole.ADMIN)
                .build());
        users.add(User.builder()
                .email("manager@moviebookingsystem.local")
                .passwordHash(passwordHasher.hash("manager123"))
                .fullName("Theatre Manager")
                .role(UserRole.THEATRE_MANAGER)
                .build());

        String[] names = {
                "Aarav Sharma", "Priya Nair", "Rohan Verma", "Sneha Iyer", "Vikram Patel",
                "Ananya Rao", "Karthik Reddy", "Meera Joshi", "Siddharth Mehta", "Divya Kulkarni",
                "Arjun Gupta", "Neha Kapoor", "Rahul Menon", "Pooja Deshmukh", "Nikhil Jain",
                "Kavya Bhat", "Aditya Singh"
        };
        for (int i = 0; i < names.length; i++) {
            String slug = names[i].toLowerCase().replace(" ", ".");
            users.add(User.builder()
                    .email(slug + "@example.com")
                    .passwordHash(defaultHash)
                    .fullName(names[i])
                    .role(UserRole.CUSTOMER)
                    .build());
        }
        return userRepository.saveAll(users);
    }

    private List<Booking> seedBookings(List<User> users, List<MovieShow> shows) {
        List<Booking> bookings = new ArrayList<>(SEED_COUNT);
        for (int i = 0; i < SEED_COUNT; i++) {
            User user = users.get(i % users.size());
            MovieShow show = shows.get(i % shows.size());
            BookingStatus status = switch (i % 5) {
                case 3 -> BookingStatus.PENDING;
                case 4 -> BookingStatus.CANCELLED;
                default -> BookingStatus.CONFIRMED;
            };
            String ref = String.format("BK-DEMO%04d", i + 1);
            BigDecimal amount = BigDecimal.valueOf(250 + ((i % 5) * 100L)).setScale(2);
            bookings.add(Booking.builder()
                    .bookingReference(ref)
                    .user(user)
                    .movieShow(show)
                    .totalAmount(amount)
                    .status(status)
                    .build());
        }
        return bookingRepository.saveAll(bookings);
    }

    private void seedBookingSeats(List<Booking> bookings, List<ShowSeat> showSeats) {
        List<BookingSeat> bookingSeats = new ArrayList<>(SEED_COUNT);
        for (int i = 0; i < SEED_COUNT; i++) {
            Booking booking = bookings.get(i % bookings.size());
            ShowSeat showSeat = showSeats.get(i % showSeats.size());
            bookingSeats.add(BookingSeat.builder()
                    .booking(booking)
                    .showSeat(showSeat)
                    .priceAtBooking(showSeat.getPrice())
                    .build());
        }
        bookingSeatRepository.saveAll(bookingSeats);
    }

    private void seedPayments(List<Booking> bookings) {
        List<Payment> payments = new ArrayList<>(SEED_COUNT);
        for (int i = 0; i < SEED_COUNT; i++) {
            Booking booking = bookings.get(i % bookings.size());
            PaymentStatus status = switch (booking.getStatus()) {
                case CONFIRMED -> PaymentStatus.SUCCESS;
                case CANCELLED -> PaymentStatus.REFUNDED;
                case EXPIRED -> PaymentStatus.FAILED;
                case PENDING -> PaymentStatus.INITIATED;
            };
            payments.add(Payment.builder()
                    .booking(booking)
                    .paymentReference(String.format("PAY-DEMO%04d", i + 1))
                    .amount(booking.getTotalAmount())
                    .status(status)
                    .providerTransactionId(String.format("TXN-%08d", 100001 + i))
                    .build());
        }
        paymentRepository.saveAll(payments);
    }
}
