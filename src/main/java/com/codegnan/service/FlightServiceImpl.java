package com.codegnan.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.codegnan.dto.FlightDto;
import com.codegnan.exceptions.FlightNotFoundException;
import com.codegnan.exceptions.RecordAlreadyExistsException;
import com.codegnan.mapper.FlightMapper;
import com.codegnan.model.Flight;
import com.codegnan.repository.FlightRepository;

@Service
public class FlightServiceImpl implements FlightService {

	private static final Logger log = LoggerFactory.getLogger(FlightServiceImpl.class);
	private final FlightRepository repository;
	private final FlightMapper mapper;

	public FlightServiceImpl(FlightRepository repository, FlightMapper mapper) {
		super();
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public FlightDto saveFlight(FlightDto flightDto) {
		log.info("Saving flight with Airline: ",flightDto.getAirline());
		repository.findByAirlineAndSourceAndDestination(flightDto.getAirline(), flightDto.getSource(),
				flightDto.getDestination()).ifPresent(f -> {
					throw new RecordAlreadyExistsException("Flight already exists");
				});
		Flight save = repository.save(mapper.toEntity(flightDto));
		return mapper.toDto(save);
	}

	@Override
	public FlightDto findById(Integer id) {
		log.info("Fetching flight By Id{} ",id);
		Flight flight = repository.findById(id)
				.orElseThrow(() -> new FlightNotFoundException("Flight not found with id " + id));
		return mapper.toDto(flight);
	}

	@Override
	public List<FlightDto> findAllFlights() {
		log.info("Fetching all flights");
		return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());

	}

	@Override
	public FlightDto updateFlight(Integer id, FlightDto flightDto) {
		log.info("Updating Flight Id{} ",id);
		Flight existingFlight = repository.findById(id)
				.orElseThrow(() -> new FlightNotFoundException("Flight not found with id " + id));
		existingFlight.setAirline(flightDto.getAirline());
		existingFlight.setSource(flightDto.getSource());
		existingFlight.setDestination(flightDto.getDestination());
		existingFlight.setDepartureTime(flightDto.getDepartureTime());
		existingFlight.setArrivalTime(flightDto.getArrivalTime());
		existingFlight.setSeatsAvailable(flightDto.getSeatsAvailable());
		existingFlight.setPrice(flightDto.getPrice());
		existingFlight.setStatus(flightDto.getStatus());
		Flight updateFlight = repository.save(existingFlight);
		return mapper.toDto(updateFlight);
	}

	@Override
	public void deleteFlight(Integer id) {
		log.info("Deleting the flight id{} ", id);
		Flight existingFlight = repository.findById(id)
				.orElseThrow(() -> new FlightNotFoundException("Flight not found with id " + id));
		repository.delete(existingFlight);
	}

	@Override
	public List<FlightDto> saveAllFlights(List<FlightDto> flightDtos) {
		log.info("Saving{} flights in bulk{} ", flightDtos.size());
		for (FlightDto dto : flightDtos) {
			Optional<Flight> existingFlight = repository.findByAirlineAndSourceAndDestination(dto.getAirline(),
					dto.getSource(), dto.getDestination());
			if (existingFlight.isPresent()) {
				throw new RecordAlreadyExistsException("flight already exists " + dto.getAirline());
			}
		}
		
		// map to dto
		List<Flight> flights = flightDtos.stream()
				.map(mapper::toEntity).collect(Collectors.toList());
		
		// save all
		List<Flight>savedFlights = repository.saveAll(flights);
		
		//map entity to dto
		
		return savedFlights.stream()
				.map(mapper::toDto).collect(Collectors.toList());
	}

}
