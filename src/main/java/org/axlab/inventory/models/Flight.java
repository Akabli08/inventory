package org.axlab.inventory.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "flight",
    indexes = {
            @Index(name = "idx_flight_number", columnList = "flightNumber"),
    }
)
@Getter
@Setter
public class Flight extends GenericModel {

    @Id
    private String id;

    @Column
    private String flightNumber;

    @Column(name = "flight_iata_code")
    private String flightIATACode;

    @Column
    private LocalDateTime startingDate;

    @Column
    private LocalDateTime landingDate;

    @Column
    private String airportOriginCode;

    @Column
    private String airportDestinationCode;
}
