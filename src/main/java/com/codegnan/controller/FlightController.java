package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.dto.FlightDto;
import com.codegnan.service.FlightService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

	private static final Logger log = LoggerFactory.getLogger(FlightController.class);
	private FlightService service;

	public FlightController(FlightService service) {
		super();
		this.service = service;
	}
	
// create user
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Create a new Flight")
	public FlightDto createFlight(@Valid @RequestBody FlightDto flightDto) {
		log.info("Creating flight with airline{} ", flightDto.getAirline());
		return service.saveFlight(flightDto);
	}
	
// get flight by id
	@GetMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Fetching flight by Id")
	public FlightDto getFlight(@PathVariable Integer id) {
		log.info("Fetching User with Id{} ", id);
		return service.findById(id);
	}

// get all flights
	@GetMapping
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Fetching all flights")
	public List<FlightDto> getAllFlights() {
		return service.findAllFlights();
	}
	
// update the flight
	@PutMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Update Flight By Id")
	public FlightDto updateFlight(
			@PathVariable Integer id,
			@Valid @RequestBody FlightDto dto) {

		return service.updateFlight(id, dto);
	}

// deleting the flight
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Operation(summary = "Deleting flight By Id")
	public void deleteFlight(@PathVariable Integer id) {
		service.deleteFlight(id);
	}

// Bulk Create Flights
	@PostMapping("/bulk")
	@ResponseStatus(HttpStatus.CREATED)
	public List<FlightDto> createFlights(
			@RequestBody List<@Valid FlightDto> dtos) {

		return service.saveAllFlights(dtos);
	}
}
