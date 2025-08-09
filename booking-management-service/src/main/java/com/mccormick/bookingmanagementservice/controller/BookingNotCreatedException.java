package com.mccormick.bookingmanagementservice.controller;

public class BookingNotCreatedException extends RuntimeException {
	public BookingNotCreatedException(String message) {
		super(message);
	}

	public BookingNotCreatedException(String message, Throwable cause) {
		super(message, cause);
	}

	public BookingNotCreatedException(Throwable cause) {
		super(cause);
	}

	public BookingNotCreatedException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

	public BookingNotCreatedException() {
	}
}
