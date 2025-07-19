package com.mccormick.bookingmanagementservice.service;

import com.mccormick.bookingmanagementservice.model.BookingInformation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Objects;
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

	@Override
	public void updateBookingInformation(Date now) {
		for (String key : redisTemplate.keys("*")) {
			for (String value : Objects.requireNonNull(redisTemplate.opsForZSet().range(key, 0, -1))) {
				String[] splitValue = value.split("-"); // [startBookingDate, endBookingDate, bookingId]

				if (splitValue.length != 3) { throw new IllegalArgumentException("Invalid z-set value: " + value); }

				if (Long.parseLong(splitValue[0]) > now.getTime()) { break; }
				else if (Long.parseLong(splitValue[1]) < now.getTime()) {
					redisTemplate.opsForZSet().remove(key, value);
				}
			}
		}
	}
}
