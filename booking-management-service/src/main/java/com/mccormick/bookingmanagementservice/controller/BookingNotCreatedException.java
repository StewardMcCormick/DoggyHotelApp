package com.mccormick.bookingmanagementservice.controller;

public class BookingNotCreatedException extends RuntimeException {
	public BookingNotCreatedException(String message) {
		super(message);
	}
}
