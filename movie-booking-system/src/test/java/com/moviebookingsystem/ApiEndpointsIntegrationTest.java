package com.moviebookingsystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class ApiEndpointsIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void openApiDocsExposeAllControllersServersTagsAndExamplesForPostman() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Movie Booking System API"))
                .andExpect(jsonPath("$.servers[0].url").value("http://localhost:8080"))
                .andExpect(jsonPath("$.tags[*].name", hasItem("Movies")))
                .andExpect(jsonPath("$.tags[*].name", hasItem("Theatres")))
                .andExpect(jsonPath("$.tags[*].name", hasItem("Shows")))
                .andExpect(jsonPath("$.tags[*].name", hasItem("Bookings")))
                .andExpect(jsonPath("$.components.schemas.ErrorResponse").exists())
                .andExpect(jsonPath("$.paths['/api/movies'].post.requestBody.content['application/json'].examples").exists())
                .andExpect(jsonPath("$.paths['/api/movies/{id}']").exists())
                .andExpect(jsonPath("$.paths['/api/theatres'].post.requestBody.content['application/json'].examples").exists())
                .andExpect(jsonPath("$.paths['/api/theatres/{id}']").exists())
                .andExpect(jsonPath("$.paths['/api/shows'].post.requestBody.content['application/json'].examples").exists())
                .andExpect(jsonPath("$.paths['/api/shows/{id}']").exists())
                .andExpect(jsonPath("$.paths['/api/bookings'].post.requestBody.content['application/json'].examples").exists())
                .andExpect(jsonPath("$.paths['/api/bookings/{reference}']").exists())
                .andExpect(jsonPath("$.paths['/api/bookings/{reference}/cancel']").exists());
    }

    @Test
    void swaggerUiIsAccessible() throws Exception {
        mockMvc.perform(get("/swagger-ui/index.html"))
                .andExpect(status().isOk())
                .andExpect(result -> {
                    String content = result.getResponse().getContentAsString();
                    org.assertj.core.api.Assertions.assertThat(content).contains("Swagger UI");
                });
    }

    @Test
    void seededEndpointsReturnDataAndSupportMutations() throws Exception {
        mockMvc.perform(get("/api/movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))));

        mockMvc.perform(get("/api/theatres").param("city", "Bengaluru"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("PVR IMAX"));

        mockMvc.perform(get("/api/shows"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))));

        mockMvc.perform(get("/api/bookings/BK-DEMO0001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bookingReference").value("BK-DEMO0001"))
                .andExpect(jsonPath("$.status").value("CONFIRMED"));

        mockMvc.perform(get("/api/movies/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message", containsString("9999")));

        String newMovieJson = """
                {
                  "title": "The Dark Knight",
                  "description": "Batman faces the Joker in Gotham City.",
                  "durationMinutes": 152,
                  "language": "English",
                  "genre": "Action",
                  "releaseDate": "2008-07-18"
                }
                """;

        mockMvc.perform(post("/api/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newMovieJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("The Dark Knight"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        String newBookingJson = """
                {
                  "userId": 1,
                  "showId": 1,
                  "totalAmount": 600.00
                }
                """;

        String bookingResponse = mockMvc.perform(post("/api/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newBookingJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.bookingReference", containsString("BK-")))
                .andExpect(jsonPath("$.status").value("CONFIRMED"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        String ref = bookingResponse.replaceAll("(?s).*\"bookingReference\":\"([^\"]+)\".*", "$1");

        mockMvc.perform(patch("/api/bookings/{reference}/cancel", ref))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"));
    }
}
