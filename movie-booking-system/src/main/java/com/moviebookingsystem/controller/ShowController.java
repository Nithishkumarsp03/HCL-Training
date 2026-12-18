package com.moviebookingsystem.controller;

import com.moviebookingsystem.dto.ErrorResponse;
import com.moviebookingsystem.dto.ShowRequest;
import com.moviebookingsystem.dto.ShowResponse;
import com.moviebookingsystem.service.ShowService;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/shows", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Tag(name = "Shows", description = "Endpoints for browsing and scheduling movie shows")
public class ShowController {

    private final ShowService showService;

    @GetMapping
    @Operation(
            operationId = "listShows",
            summary = "List shows",
            description = "Retrieve all scheduled shows, optionally filtered by movie ID."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Shows retrieved successfully",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    array = @ArraySchema(schema = @Schema(implementation = ShowResponse.class))
            )
    )
    public ResponseEntity<List<ShowResponse>> getShows(
            @Parameter(description = "Filter by movie ID", example = "1") @RequestParam(required = false) Long movieId) {
        return ResponseEntity.ok(showService.getShows(movieId));
    }

    @GetMapping("/{id}")
    @Operation(
            operationId = "getShowById",
            summary = "Get show by ID",
            description = "Retrieve details of a single show by its ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Show found",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ShowResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Show not found",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<ShowResponse> getShowById(
            @Parameter(description = "Show ID", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(showService.getShowById(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "createShow",
            summary = "Schedule a show",
            description = "Create a new showtime for a movie on a screen (JWT required).",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Show scheduling details",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ShowRequest.class),
                    examples = @ExampleObject(
                            name = "CreateShowExample",
                            summary = "Schedule Inception on Screen 1",
                            value = """
                                    {
                                      "movieId": 1,
                                      "screenId": 1,
                                      "startTime": "2026-12-20T18:30:00",
                                      "endTime": "2026-12-20T21:00:00"
                                    }
                                    """
                    )
            )
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Show scheduled successfully",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ShowResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid show payload or time range",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Missing, invalid, expired, or revoked JWT",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Movie or screen not found",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<ShowResponse> createShow(@Valid @RequestBody ShowRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(showService.createShow(request));
    }
}
