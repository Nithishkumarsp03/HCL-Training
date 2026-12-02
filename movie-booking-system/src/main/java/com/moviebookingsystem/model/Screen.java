@Entity
@Table(
        name = "screens",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"theatre_id", "screen_number"}
        )
)
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "theatre_id", nullable = false)
    private Theatre theatre;

    @Column(name = "screen_number", nullable = false)
    private Integer screenNumber;

    private String name;
}