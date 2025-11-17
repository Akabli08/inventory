package org.axlab.inventory.services.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axlab.inventory.constans.ExceptionConstans;
import org.axlab.inventory.dtos.FlightDto;
import org.axlab.inventory.dtos.PageDto;
import org.axlab.inventory.dtos.criterias.FlightCriteria;
import org.axlab.inventory.dtos.responses.GenericResponse;
import org.axlab.inventory.exceptions.CustomerException;
import org.axlab.inventory.mappers.FlightMapper;
import org.axlab.inventory.models.Flight;
import org.axlab.inventory.repositories.FlightRepository;
import org.axlab.inventory.repositories.specifications.FlightSpecification;
import org.axlab.inventory.services.FlightService;
import org.axlab.inventory.utils.SpecificationUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
@Slf4j
public class FlightServiceImpl implements FlightService {

    private FlightRepository fightRepository;
    private FlightMapper flightMapper;

    @Override
    public PageDto<FlightDto> getAllByCriteria(FlightCriteria criteria) {
        final PageRequest pageRequest = SpecificationUtils.getPageRequest(criteria);
        FlightSpecification specification = new FlightSpecification(criteria);
        final Page<Flight> flightsPage = fightRepository.findAll(specification, pageRequest);
        final List<FlightDto> flightDtos = flightMapper.entitiesToDtos(flightsPage.getContent());
        return new PageDto<FlightDto>(flightDtos, flightsPage.getSize(), flightsPage.getTotalElements());
    }

    @Override
    public FlightDto getById(String id) {
        if (id == null || id.isBlank())
            throw new CustomerException(ExceptionConstans.REQUEST_DATA_INVALID, HttpStatus.BAD_REQUEST);

        Flight flight = fightRepository.findById(id)
                .orElseThrow(() -> new CustomerException(ExceptionConstans.DATA_NOT_FOUND, HttpStatus.NOT_FOUND));
        return flightMapper.entityToDto(flight);
    }

    @Override
    public FlightDto save(FlightDto flightDto) {
        isSaveFlightRequestValid(flightDto);

        Flight flight = flightMapper.dtoToEntity(flightDto);
        flight.setId(UUID.randomUUID().toString());
        flight = fightRepository.save(flight);
        return flightMapper.entityToDto(flight);
    }

    @Override
    public FlightDto update(String id, FlightDto flightDto) {
        isUpdateFlightRequestValid(flightDto);
        Flight existingFlight = fightRepository.findById(id)
                .orElseThrow(() -> new CustomerException(ExceptionConstans.DATA_NOT_FOUND, HttpStatus.NOT_FOUND));

        Flight flightToUpdate = flightMapper.dtoToEntity(flightDto);
        flightToUpdate.setId(existingFlight.getId());

        Flight updatedFlight = fightRepository.save(flightToUpdate);
        return flightMapper.entityToDto(updatedFlight);
    }

    @Override
    public GenericResponse deleteById(String id) {
        Flight existingFlight = fightRepository.findById(id)
                .orElseThrow(() -> new CustomerException(ExceptionConstans.DATA_NOT_FOUND, HttpStatus.NOT_FOUND));

        fightRepository.delete(existingFlight);
        GenericResponse response = new GenericResponse();
        return response;
    }

    private void isSaveFlightRequestValid(FlightDto flightDto) {
        // Functional validation logic
        if (
                flightDto != null &&
                StringUtils.hasText(flightDto.getFlightNumber()) &&
                flightDto.getFlightNumber().length() != 4 &&
                StringUtils.hasText(flightDto.getFlightIATACode()) &&
                StringUtils.hasText(flightDto.getAirportOriginCode()) &&
                StringUtils.hasText(flightDto.getAirportDestinationCode()) &&
                flightDto.getStartingDate() != null &&
                flightDto.getLandingDate() != null &&
                flightDto.getLandingDate().isAfter(flightDto.getStartingDate())
        )
            throw new CustomerException(ExceptionConstans.REQUEST_DATA_INVALID, HttpStatus.BAD_REQUEST);
    }

    private void isUpdateFlightRequestValid(FlightDto flightDto) {
        // Functional validation logic
        if (
                flightDto != null &&
                        StringUtils.hasText(flightDto.getFlightNumber()) &&
                        flightDto.getFlightNumber().length() != 4 &&
                        StringUtils.hasText(flightDto.getFlightIATACode()) &&
                        StringUtils.hasText(flightDto.getAirportOriginCode()) &&
                        StringUtils.hasText(flightDto.getAirportDestinationCode()) &&
                        flightDto.getStartingDate() != null &&
                        flightDto.getLandingDate() != null &&
                        flightDto.getLandingDate().isAfter(flightDto.getStartingDate())
        )
            throw new CustomerException(ExceptionConstans.REQUEST_DATA_INVALID, HttpStatus.BAD_REQUEST);
    }
}
