package com.codegnan.mapper;

import com.codegnan.dto.FlightDto;
import com.codegnan.model.Flight;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-11T19:03:26+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 25.0.1 (Eclipse Adoptium)"
)
@Component
public class FlightMapperImpl implements FlightMapper {

    @Override
    public FlightDto toDto(Flight flight) {
        if ( flight == null ) {
            return null;
        }

        FlightDto flightDto = new FlightDto();

        flightDto.setId( flight.getId() );
        flightDto.setAirline( flight.getAirline() );
        flightDto.setSource( flight.getSource() );
        flightDto.setDestination( flight.getDestination() );
        flightDto.setDepartureTime( flight.getDepartureTime() );
        flightDto.setArrivalTime( flight.getArrivalTime() );
        flightDto.setSeatsAvailable( flight.getSeatsAvailable() );
        flightDto.setPrice( flight.getPrice() );
        flightDto.setStatus( flight.getStatus() );

        return flightDto;
    }

    @Override
    public Flight toEntity(FlightDto flightDto) {
        if ( flightDto == null ) {
            return null;
        }

        Flight flight = new Flight();

        flight.setId( flightDto.getId() );
        flight.setAirline( flightDto.getAirline() );
        flight.setSource( flightDto.getSource() );
        flight.setDestination( flightDto.getDestination() );
        flight.setDepartureTime( flightDto.getDepartureTime() );
        flight.setArrivalTime( flightDto.getArrivalTime() );
        flight.setSeatsAvailable( flightDto.getSeatsAvailable() );
        flight.setPrice( flightDto.getPrice() );
        flight.setStatus( flightDto.getStatus() );

        return flight;
    }
}
