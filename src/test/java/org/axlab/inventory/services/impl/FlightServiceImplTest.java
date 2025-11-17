package org.axlab.inventory.services.impl;

import org.axlab.inventory.dtos.FlightDto;
import org.axlab.inventory.exceptions.CustomerException;
import org.axlab.inventory.mappers.FlightMapper;
import org.axlab.inventory.models.Flight;
import org.axlab.inventory.repositories.FlightRepository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class FlightServiceImplTest {

    @Mock
    private FlightRepository fightRepository;
    @Mock
    private FlightMapper flightMapper;
    @InjectMocks
    private FlightServiceImpl flightServiceImpl;

    @Nested
    public class FindAllByCriteriaTests {

    }

    @Nested
    public class findByIdTests {

        @Test
        public void shouldThrowExceptionWhenIdNull() {
            String nullId = null;
            assertThrows(CustomerException.class, () -> {
                flightServiceImpl.getById(nullId);
            });
        }

        @Test
        public void shouldThrowExceptionWhenIdIsBlank() {
            String blankId = "    ";
            assertThrows(CustomerException.class, () -> {
                flightServiceImpl.getById(blankId);
            });
        }

        @Test
        public void shouldThrowExceptionWhenIsNotExists() {
            Mockito.when(fightRepository.findById(Mockito.anyString()))
                    .thenReturn(Optional.empty());

            assertThrows(CustomerException.class, () -> {
                flightServiceImpl.getById("id");
            });
        }

        @Test
        public void shouldReturnValueWhenIsExists() {
            FlightDto expectedDto = new FlightDto();
            expectedDto.setId("id");
            expectedDto.setFlightIATACode("IATACode");
            expectedDto.setFlightNumber("FlightNumber");
            expectedDto.setAirportOriginCode("OrigineCode");
            expectedDto.setAirportDestinationCode("DestinationCode");


            Mockito.when(fightRepository.findById(Mockito.anyString()))
                    .thenReturn(Optional.of(new Flight()));

            Mockito.when(flightMapper.entityToDto(Mockito.any()))
                    .thenReturn(expectedDto);

            final FlightDto resultDto = flightServiceImpl.getById("id");

            org.assertj.core.api.Assertions.assertThat(resultDto)
                    .usingRecursiveComparison()
                    .isEqualTo(expectedDto);
        }
    }
}