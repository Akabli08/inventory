package org.axlab.inventory.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.axlab.inventory.dtos.FlightDto;
import org.axlab.inventory.dtos.PageDto;
import org.axlab.inventory.dtos.criterias.FlightCriteria;
import org.axlab.inventory.dtos.responses.GenericResponse;
import org.axlab.inventory.services.FlightService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/flights")
@AllArgsConstructor
public class FlightConroller {

    private final FlightService flightService;

    @GetMapping
    @Operation(
            summary = "Return list of flight by criteria of search",
            description = "This EndPoint allows get a list of flight based on the criteria of search"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "SUCCESSFULLY CALLED",
                    content = @Content(schema = @Schema(implementation = FlightCriteria.class))
            ),
    })
    public ResponseEntity getAllFlights(@ModelAttribute FlightCriteria criteria) {
        final PageDto<FlightDto> responses = flightService.getAllByCriteria(criteria);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("{id}")
    @Operation(
            summary = "Return list of flight by the id",
            description = "This EndPoint allows get a list of flight based on id"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "SUCCESSFULLY CALLED",
                    content = @Content(schema = @Schema(implementation = String.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "NOT FOUND"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "BAD REQUEST"
            ),
    })
    public ResponseEntity getFlightById(@PathVariable String id) {
        final FlightDto response = flightService.getById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    @Operation(
            summary = "Create a flight",
            description = "This EndPoint allows to create a new flight only for user who has ADMIN authority"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "SUCCESSFULLY CREATED",
                    content = @Content(schema = @Schema(implementation = String.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "BAD REQUEST",
                    content = @Content(schema = @Schema(implementation = String.class))
            ),
    })
    public ResponseEntity saveFlight(@RequestBody FlightDto flightDto) {
        final FlightDto response = flightService.save(flightDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("{id}")
    @Operation(
            summary = "Update a flight",
            description = "This EndPoint allows to update a existing flight"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "SUCCESSFULLY UPDATED",
                    content = @Content(schema = @Schema(implementation = String.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "BAD REQUEST"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "NOT FOUND"
            ),
    })
    public ResponseEntity updateFlight(@PathVariable("id") String id, @RequestBody FlightDto flightDto) {
        final FlightDto response = flightService.update(id, flightDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{id}")
    @Operation(
            summary = "Create a flight",
            description = "This EndPoint allows to delete a existing flight only for user who has ADMIN authority"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "SUCCESSFULLY DELETED",
                    content = @Content(schema = @Schema(implementation = String.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "BAD REQUEST",
                    content = @Content(schema = @Schema(implementation = String.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "NOT FOUND",
                    content = @Content(schema = @Schema(implementation = String.class))
            ),
    })
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity deleteFlight(@PathVariable("id") String id) {
        final GenericResponse response = flightService.deleteById(id);
        return ResponseEntity.ok(response);
    }
}
