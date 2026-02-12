package com.codegnan.exceptions;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

public class GlobalExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	private ResponseEntity<ErrorAPI> buildError(HttpStatus status, String error, String message, String path) {
		ErrorAPI apiError = new ErrorAPI();
		apiError.setLocalDateTime(LocalDateTime.now());
		apiError.setStatus(status.value());
		apiError.setError(error);
		apiError.setMessage(message);
		apiError.setPath(path);
		return new ResponseEntity<>(apiError, status);
	}
	
	@ExceptionHandler(FlightNotFoundException.class)
	public ResponseEntity<ErrorAPI> handleNotFound(
			FlightNotFoundException ex,
			HttpServletRequest request) {

		return buildError(HttpStatus.NOT_FOUND,
				"Flight Not Found",
				ex.getMessage(),
				request.getRequestURI());
	}
	
	@ExceptionHandler(RecordAlreadyExistsException.class)
	public ResponseEntity<ErrorAPI> handleDuplicate(
			RecordAlreadyExistsException ex,
			HttpServletRequest request) {

		return buildError(HttpStatus.CONFLICT,
				"Duplicate Record",
				ex.getMessage(),
				request.getRequestURI());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorAPI> handleValidation(
			MethodArgumentNotValidException ex,
			HttpServletRequest request) {

		String errors = ex.getBindingResult()
				.getFieldErrors()
				.stream()
				.map(err -> err.getField() + ": " + err.getDefaultMessage())
				.collect(Collectors.joining(", "));

		return buildError(HttpStatus.BAD_REQUEST,
				"Validation Failed",
				errors,
				request.getRequestURI());
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorAPI> handleMalformed(
			HttpMessageNotReadableException ex,
			HttpServletRequest request) {

		return buildError(HttpStatus.BAD_REQUEST,
				"Invalid Input",
				"Malformed JSON request",
				request.getRequestURI());
	}

	@ExceptionHandler(ObjectOptimisticLockingFailureException.class)
	public ResponseEntity<ErrorAPI> handleOptimistic(
			ObjectOptimisticLockingFailureException ex,
			HttpServletRequest request) {

		return buildError(HttpStatus.CONFLICT,
				"Concurrent Update",
				"Record updated by another user",
				request.getRequestURI());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorAPI> handleGeneric(
			Exception ex,
			HttpServletRequest request) {

		log.error("Unexpected error", ex);

		return buildError(HttpStatus.INTERNAL_SERVER_ERROR,
				"Internal Server Error",
				"Unexpected error occurred",
				request.getRequestURI());
	}
}
