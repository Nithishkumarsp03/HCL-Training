package com.moviebookingsystem.controller;

import com.moviebookingsystem.common.enums.MovieStatus;
import com.moviebookingsystem.dto.ErrorResponse;
import com.moviebookingsystem.dto.MovieRequest;
import com.moviebookingsystem.dto.MovieResponse;
import com.moviebookingsystem.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/movies", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Tag(name = "Movies", description = "Endpoints for browsing and managing movies")
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    @Operation(
            operationId = "listMovies",
            summary = "List movies",
            description = "Retrieve all movies, optionally filtered by status or genre."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Movies retrieved successfully",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    array = @ArraySchema(schema = @Schema(implementation = MovieResponse.class))
            )
    )
    public ResponseEntity<List<MovieResponse>> getMovies(
            @Parameter(description = "Filter by movie status", example = "ACTIVE")
            @RequestParam(required = false) MovieStatus status,
            @Parameter(description = "Filter by genre (case-insensitive)", example = "Sci-Fi")
            @RequestParam(required = false) String genre) {
        return ResponseEntity.ok(movieService.getMovies(status, genre));
    }

    @GetMapping("/{id}")
    @Operation(
            operationId = "getMovieById",
            summary = "Get movie by ID",
            description = "Retrieve details of a single movie by its ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Movie found",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = MovieResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Movie not found",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<MovieResponse> getMovieById(
            @Parameter(description = "Movie ID", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "createMovie",
            summary = "Create a movie",
            description = "Add a new movie to the catalog (JWT required).",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Movie details to create",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = MovieRequest.class),
                    examples = @ExampleObject(
                            name = "CreateMovieExample",
                            summary = "Sample new movie",
                            value = """
                                    {
                                      "title": "The Dark Knight",
                                      "description": "Batman raises the stakes in his war on crime in Gotham City.",
                                      "durationMinutes": 152,
                                      "language": "English",
                                      "genre": "Action",
                                      "releaseDate": "2008-07-18",
                                      "posterUrl": "https://example.com/posters/dark-knight.jpg",
                                      "status": "ACTIVE"
                                    }
                                    """
                    )
            )
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Movie created successfully",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = MovieResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid movie payload",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Missing, invalid, expired, or revoked JWT",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<MovieResponse> createMovie(@Valid @RequestBody MovieRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movieService.createMovie(request));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "updateMovie",
            summary = "Update a movie",
            description = "Update an existing movie by its ID (JWT required).",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Updated movie details",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = MovieRequest.class),
                    examples = @ExampleObject(
                            name = "UpdateMovieExample",
                            summary = "Sample movie update",
                            value = """
                                    {
                                      "title": "Inception (IMAX Remastered)",
                                      "description": "A thief who steals corporate secrets through dream-sharing technology.",
                                      "durationMinutes": 148,
                                      "language": "English",
                                      "genre": "Sci-Fi",
                                      "releaseDate": "2010-07-16",
                                      "posterUrl": "https://example.com/posters/inception-imax.jpg",
                                      "status": "ACTIVE"
                                    }
                                    """
                    )
            )
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Movie updated successfully",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = MovieResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid movie payload",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Missing, invalid, expired, or revoked JWT",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Movie not found",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<MovieResponse> updateMovie(
            @Parameter(description = "Movie ID", example = "1") @PathVariable Long id,
            @Valid @RequestBody MovieRequest request) {
        return ResponseEntity.ok(movieService.updateMovie(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(
            operationId = "deleteMovie",
            summary = "Delete a movie",
            description = "Remove a movie from the catalog by its ID (JWT required).",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Movie deleted successfully"),
            @ApiResponse(
                    responseCode = "401",
                    description = "Missing, invalid, expired, or revoked JWT",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Movie not found",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<Void> deleteMovie(
            @Parameter(description = "Movie ID", example = "2") @PathVariable Long id) {
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }
}
