package org.axlab.inventory.services;

import org.axlab.inventory.dtos.FlightDto;
import org.axlab.inventory.dtos.PageDto;
import org.axlab.inventory.dtos.criterias.FlightCriteria;
import org.axlab.inventory.dtos.responses.GenericResponse;

public interface FlightService {
    PageDto<FlightDto> getAllByCriteria(FlightCriteria criteria);

    FlightDto getById(String id);

    FlightDto save(FlightDto flightDto);

    FlightDto update(String id, FlightDto flightDto);

    GenericResponse deleteById(String id);

}
