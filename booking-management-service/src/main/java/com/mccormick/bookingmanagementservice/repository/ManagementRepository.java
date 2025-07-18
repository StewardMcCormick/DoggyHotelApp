package com.mccormick.bookingmanagementservice.repository;

public interface ManagementRepository {

	String saveBooking(String redisId, String bookingId);
}
