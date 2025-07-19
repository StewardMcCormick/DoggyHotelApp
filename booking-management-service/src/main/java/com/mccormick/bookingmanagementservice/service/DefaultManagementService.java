package com.mccormick.bookingmanagementservice.service;

import com.mccormick.bookingmanagementservice.model.BookingInformation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class DefaultManagementService implements ManagementService {

	private final RedisTemplate<String, String> redisTemplate;

	@Override
	public boolean isBookingPossible(BookingInformation bookingInformation) {
		Set<String> redisKeys = redisTemplate.keys("*");

		return false;
	}
}
