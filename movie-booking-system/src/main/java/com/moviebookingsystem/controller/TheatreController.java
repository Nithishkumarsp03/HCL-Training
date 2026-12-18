package com.moviebookingsystem.controller;

import com.moviebookingsystem.dto.ErrorResponse;
import com.moviebookingsystem.dto.TheatreRequest;
import com.moviebookingsystem.dto.TheatreResponse;
import com.moviebookingsystem.service.TheatreService;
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
@RequestMapping(value = "/api/theatres", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Tag(name = "Theatres", description = "Endpoints for browsing and managing theatres")
public class TheatreController {

    private final TheatreService theatreService;

    @GetMapping
    @Operation(
            operationId = "listTheatres",
            summary = "List theatres",
            description = "Retrieve all theatres, optionally filtered by city."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Theatres retrieved successfully",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    array = @ArraySchema(schema = @Schema(implementation = TheatreResponse.class))
            )
    )
    public ResponseEntity<List<TheatreResponse>> getTheatres(
            @Parameter(description = "Filter by city (case-insensitive)", example = "Bengaluru")
            @RequestParam(required = false) String city) {
        return ResponseEntity.ok(theatreService.getTheatres(city));
    }

    @GetMapping("/{id}")
    @Operation(
            operationId = "getTheatreById",
            summary = "Get theatre by ID",
            description = "Retrieve details of a single theatre by its ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Theatre found",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = TheatreResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Theatre not found",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<TheatreResponse> getTheatreById(
            @Parameter(description = "Theatre ID", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(theatreService.getTheatreById(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "createTheatre",
            summary = "Create a theatre",
            description = "Register a new theatre (JWT required).",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Theatre details to register",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = TheatreRequest.class),
                    examples = @ExampleObject(
                            name = "CreateTheatreExample",
                            summary = "Sample new theatre",
                            value = """
                                    {
                                      "name": "INOX Garuda",
                                      "city": "Bengaluru",
                                      "address": "Garuda Mall, Magrath Road"
                                    }
                                    """
                    )
            )
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Theatre created successfully",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = TheatreResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid theatre payload",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Missing, invalid, expired, or revoked JWT",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<TheatreResponse> createTheatre(@Valid @RequestBody TheatreRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(theatreService.createTheatre(request));
    }
}
