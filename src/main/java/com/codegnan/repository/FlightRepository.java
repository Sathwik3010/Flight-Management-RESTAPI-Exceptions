package com.codegnan.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.model.Flight;
@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer>{

	Optional<Flight> findByAirlineAndSourceAndDestination(
			String airline, String source, String destination);
}
