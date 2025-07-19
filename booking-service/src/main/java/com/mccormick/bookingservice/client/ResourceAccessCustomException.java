package com.mccormick.bookingservice.client;

public class ResourceAccessCustomException extends RuntimeException {
	public ResourceAccessCustomException(String message) {
		super(message);
	}
}
