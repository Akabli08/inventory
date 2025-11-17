package org.axlab.inventory.mappers;

import org.axlab.inventory.dtos.FlightDto;
import org.axlab.inventory.models.Flight;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface FlightMapper {

    FlightDto entityToDto(Flight flight);

    Flight dtoToEntity(FlightDto flightDto);

    List<FlightDto> entitiesToDtos(List<Flight> flights);
}