package com.moviebookingsystem;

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
import com.moviebookingsystem.security.JwtAuthenticationFilter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class ApiEndpointsIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private TheatreRepository theatreRepository;

    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private MovieShowRepository movieShowRepository;

    @Autowired
    private ShowSeatRepository showSeatRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingSeatRepository bookingSeatRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext)
                .addFilters(jwtAuthenticationFilter)
                .build();
    }

    @Test
    void databaseIsSeededWithTwentyRecordsPerModel() {
        assertThat(movieRepository.count()).isGreaterThanOrEqualTo(20);
        assertThat(theatreRepository.count()).isGreaterThanOrEqualTo(20);
        assertThat(screenRepository.count()).isGreaterThanOrEqualTo(20);
        assertThat(seatRepository.count()).isGreaterThanOrEqualTo(20);
        assertThat(movieShowRepository.count()).isGreaterThanOrEqualTo(20);
        assertThat(showSeatRepository.count()).isGreaterThanOrEqualTo(20);
        assertThat(userRepository.count()).isGreaterThanOrEqualTo(20);
        assertThat(bookingRepository.count()).isGreaterThanOrEqualTo(20);
        assertThat(bookingSeatRepository.count()).isGreaterThanOrEqualTo(20);
        assertThat(paymentRepository.count()).isGreaterThanOrEqualTo(20);
    }

    @Test
    void openApiDocsExposeJwtSecuritySchemeAndAllEndpoints() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Movie Booking System API"))
                .andExpect(jsonPath("$.info.description", containsString("JwtAuthenticationFilter")))
                .andExpect(jsonPath("$.servers[0].url").value("http://localhost:8080"))
                .andExpect(jsonPath("$.components.securitySchemes.bearerAuth.scheme").value("bearer"))
                .andExpect(jsonPath("$.components.securitySchemes.bearerAuth.bearerFormat").value("JWT"))
                .andExpect(jsonPath("$.tags[*].name", hasItem("Authentication")))
                .andExpect(jsonPath("$.tags[*].name", hasItem("Movies")))
                .andExpect(jsonPath("$.tags[*].name", hasItem("Theatres")))
                .andExpect(jsonPath("$.tags[*].name", hasItem("Shows")))
                .andExpect(jsonPath("$.tags[*].name", hasItem("Bookings")))
                .andExpect(jsonPath("$.components.schemas.ErrorResponse.properties.fieldErrors").exists())
                .andExpect(jsonPath("$.components.schemas.ErrorResponse.properties.path").exists())
                .andExpect(jsonPath("$.paths['/api/auth/register'].post.requestBody.content['application/json'].examples").exists())
                .andExpect(jsonPath("$.paths['/api/auth/login'].post.requestBody.content['application/json'].examples").exists())
                .andExpect(jsonPath("$.paths['/api/auth/me'].get.security[0].bearerAuth").exists())
                .andExpect(jsonPath("$.paths['/api/auth/logout'].post.security[0].bearerAuth").exists())
                .andExpect(jsonPath("$.paths['/api/movies'].post.security[0].bearerAuth").exists())
                .andExpect(jsonPath("$.paths['/api/theatres'].post.security[0].bearerAuth").exists())
                .andExpect(jsonPath("$.paths['/api/shows'].post.security[0].bearerAuth").exists())
                .andExpect(jsonPath("$.paths['/api/bookings'].get.security[0].bearerAuth").exists())
                .andExpect(jsonPath("$.paths['/api/bookings'].post.security[0].bearerAuth").exists())
                .andExpect(jsonPath("$.paths['/api/bookings/{reference}']").exists())
                .andExpect(jsonPath("$.paths['/api/bookings/{reference}/cancel']").exists());
    }

    @Test
    void swaggerUiIsAccessible() throws Exception {
        mockMvc.perform(get("/swagger-ui/index.html"))
                .andExpect(status().isOk())
                .andExpect(result -> assertThat(result.getResponse().getContentAsString()).contains("Swagger UI"));
    }

    @Test
    void jwtMiddlewareProtectsRoutesAndSupportsLoginMeLogoutAndRegister() throws Exception {
        mockMvc.perform(get("/api/auth/me"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.path").value("/api/auth/me"));

        mockMvc.perform(get("/api/bookings"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.path").value("/api/bookings"));

        mockMvc.perform(post("/api/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Blocked\"}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401));

        String demoLoginJson = """
                {
                  "email": "demo@moviebookingsystem.local",
                  "password": "demo123"
                }
                """;

        String loginBody = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(demoLoginJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token", not(startsWith("mbs_"))))
                .andExpect(jsonPath("$.token", matchesPattern("^[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+$")))
                .andExpect(jsonPath("$.tokenType").value("Bearer"))
                .andExpect(jsonPath("$.expiresInSeconds").value(3600))
                .andExpect(jsonPath("$.email").value("demo@moviebookingsystem.local"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        String jwt = extractToken(loginBody);

        String tamperedJwt = jwt.substring(0, jwt.length() - 2) + "xx";
        mockMvc.perform(get("/api/auth/me")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tamperedJwt))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401));

        mockMvc.perform(get("/api/auth/me")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("demo@moviebookingsystem.local"))
                .andExpect(jsonPath("$.fullName").value("Demo Customer"));

        mockMvc.perform(post("/api/auth/logout")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/auth/me")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.message", containsString("revoked")));

        String invalidLoginJson = """
                {
                  "email": "demo@moviebookingsystem.local",
                  "password": "wrong-password"
                }
                """;

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidLoginJson))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401));

        String registerJson = """
                {
                  "fullName": "Alice Johnson",
                  "email": "alice@example.com",
                  "password": "secret123",
                  "role": "CUSTOMER"
                }
                """;

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.token", matchesPattern("^[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+$")))
                .andExpect(jsonPath("$.email").value("alice@example.com"))
                .andExpect(jsonPath("$.fullName").value("Alice Johnson"));

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerJson))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.path").value("/api/auth/register"));

        String invalidRegisterJson = """
                {
                  "fullName": "",
                  "email": "not-an-email",
                  "password": "123"
                }
                """;

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRegisterJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.fieldErrors.fullName").exists())
                .andExpect(jsonPath("$.fieldErrors.email").exists())
                .andExpect(jsonPath("$.fieldErrors.password").exists());
    }

    @Test
    void seededPublicAndAuthenticatedEndpointsReturnDataAndSupportMutations() throws Exception {
        mockMvc.perform(get("/api/movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(20))));

        mockMvc.perform(get("/api/theatres").param("city", "Bengaluru"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("PVR IMAX"));

        mockMvc.perform(get("/api/shows"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(20))));

        mockMvc.perform(get("/api/movies/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.path").value("/api/movies/9999"))
                .andExpect(jsonPath("$.message", containsString("9999")));

        String loginBody = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"demo@moviebookingsystem.local\",\"password\":\"demo123\"}"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        String jwt = extractToken(loginBody);

        mockMvc.perform(get("/api/bookings/BK-DEMO0001")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bookingReference").value("BK-DEMO0001"))
                .andExpect(jsonPath("$.status").value("CONFIRMED"));

        String newMovieJson = """
                {
                  "title": "Avatar: The Way of Water",
                  "description": "Jake Sully lives with his newfound family on Pandora.",
                  "durationMinutes": 192,
                  "language": "English",
                  "genre": "Sci-Fi",
                  "releaseDate": "2022-12-16"
                }
                """;

        mockMvc.perform(post("/api/movies")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newMovieJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Avatar: The Way of Water"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        String newBookingJson = """
                {
                  "userId": 1,
                  "showId": 1,
                  "totalAmount": 600.00
                }
                """;

        String bookingResponse = mockMvc.perform(post("/api/bookings")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newBookingJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.bookingReference", containsString("BK-")))
                .andExpect(jsonPath("$.status").value("CONFIRMED"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        String ref = bookingResponse.replaceAll("(?s).*\"bookingReference\":\"([^\"]+)\".*", "$1");

        mockMvc.perform(patch("/api/bookings/{reference}/cancel", ref)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"));

        mockMvc.perform(patch("/api/bookings/{reference}/cancel", ref)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }

    private String extractToken(String jsonResponse) {
        return jsonResponse.replaceAll("(?s).*\"token\":\"([^\"]+)\".*", "$1");
    }
}
