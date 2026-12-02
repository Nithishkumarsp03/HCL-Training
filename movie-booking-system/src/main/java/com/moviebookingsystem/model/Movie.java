import com.moviebookingsystem.common.enums.MovieStatus.java;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    private Integer durationMinutes;

    private String language;

    private String genre;

    private LocalDate releaseDate;

    private String posterUrl;

    @Enumerated(EnumType.STRING)
    private MovieStatus status = MovieStatus.ACTIVE;

}