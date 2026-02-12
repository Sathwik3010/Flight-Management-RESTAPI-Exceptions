package com.codegnan.mapper;

import org.mapstruct.Mapper;

import com.codegnan.dto.FlightDto;
import com.codegnan.model.Flight;

@Mapper(componentModel = "spring")
public interface FlightMapper {
	FlightDto toDto(Flight flight);
	
	Flight toEntity(FlightDto flightDto);
}
