package org.axlab.inventory.dtos.criterias;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class FlightCriteria extends GenericCriteria {

    private String id;

    private String flightNumber;

    private String flightIATACode;

    private LocalDateTime startingDate;

    private LocalDateTime landingDate;

    private String airportOriginCode;

    private String airportDestinationCode;

    public Map<String, Object> getEquals() {
        Map<String, Object> equals = super.getEquals();

        if (this.id != null)
            equals.put("id", this.id);

        if (this.flightNumber != null)
            equals.put("flightNumber", this.flightNumber);

        if (this.flightIATACode != null)
            equals.put("flightIATACode", this.flightIATACode);

        if (this.airportOriginCode != null)
            equals.put("id", this.airportOriginCode);

        if (this.airportDestinationCode != null)
            equals.put("id", this.airportDestinationCode);

        return equals;
    }
}
