package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.FlightDto;

public interface FlightService {

	FlightDto saveFlight(FlightDto flightDto);

	FlightDto findById(Integer id);

	List<FlightDto> findAllFlights();

	FlightDto updateFlight(Integer id, FlightDto flightDto);

	void deleteFlight(Integer id);

	List<FlightDto> saveAllFlights(List<FlightDto> flightDtos);
}
