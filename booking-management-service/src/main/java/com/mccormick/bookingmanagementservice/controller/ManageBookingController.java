package com.mccormick.bookingmanagementservice.controller;

import com.mccormick.bookingmanagementservice.model.Booking;
import com.mccormick.bookingmanagementservice.service.ManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("booking-management-api/v1/")
@RequiredArgsConstructor
public class ManageBookingController {

	private final ManagementService managementService;

	@PostMapping
	public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
		Booking createdBooking = managementService.addBookingInformation(booking);
		return ResponseEntity.ok().body(createdBooking);
	}

	@ExceptionHandler(BookingNotCreatedException.class)
	private ResponseEntity<ErrorResponse> handleBookingNotCreatedException(BookingNotCreatedException ex) {
		return ResponseEntity.badRequest().body(new ErrorResponse(
				400, ex.getMessage()
		));
	}
}
