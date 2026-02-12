package com.codegnan.dto;

import java.time.LocalDateTime;

import com.codegnan.model.FlightStatus;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FlightDto {

	private Integer id;
	
	@NotNull(message = "Airline cannot be blank")
	private String airline;
	
	@NotNull(message = "Source cannot be blank")
	private String source;
	
	@NotNull(message = "Destination cannot be blank")
	private String destination;
	
	@NotNull(message = "Departure time required")
	private LocalDateTime departureTime;
	
	@NotNull(message = "Arrival time required")
	private LocalDateTime arrivalTime;
	
	@Min(value = 1, message = "Seats must be greater than 0")
	private int seatsAvailable;
	
	@Min(value = 1, message = "Price must be greater than 0")
	private double price;
	
	@Min(value = 1, message = "Price must be greater than 0")
	private FlightStatus status;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getAirline() {
		return airline;
	}

	public void setAirline(String airline) {
		this.airline = airline;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public LocalDateTime getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}

	public LocalDateTime getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(LocalDateTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public int getSeatsAvailable() {
		return seatsAvailable;
	}

	public void setSeatsAvailable(int seatsAvailable) {
		this.seatsAvailable = seatsAvailable;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public FlightStatus getStatus() {
		return status;
	}

	public void setStatus(FlightStatus status) {
		this.status = status;
	}
	
	
}
