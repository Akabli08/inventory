package org.axlab.inventory.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class FlightDto extends GenericDto {

    private String id;

    private String flightNumber;

    private String flightIATACode;

    private LocalDateTime startingDate;

    private LocalDateTime landingDate;

    private String airportOriginCode;

    private String airportDestinationCode;
}
