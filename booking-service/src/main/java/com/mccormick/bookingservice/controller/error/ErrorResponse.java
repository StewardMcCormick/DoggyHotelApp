package com.mccormick.bookingservice.controller.error;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ErrorResponse {

	private final int status;

	private final HttpStatus error;

	private final String message;

	private final long timestamp;

	public ErrorResponse(int status, HttpStatus error, String message) {
		this.status = status;
		this.error = error;
		this.message = message;
		this.timestamp = System.currentTimeMillis();
	}
}
