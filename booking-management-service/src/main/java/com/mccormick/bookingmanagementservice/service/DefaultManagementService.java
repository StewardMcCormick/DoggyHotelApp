package com.mccormick.bookingmanagementservice.service;

import com.mccormick.bookingmanagementservice.controller.BookingNotCreatedException;
import com.mccormick.bookingmanagementservice.model.Booking;
import com.mccormick.bookingmanagementservice.model.BookingInformation;
import com.mccormick.bookingmanagementservice.model.Cell;
import com.mccormick.bookingmanagementservice.util.BookingPossibilityChecker;
import com.mccormick.bookingmanagementservice.util.SavingInformation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class DefaultManagementService implements ManagementService {

	private final BookingPossibilityChecker bookingPossibilityChecker;

	private final RedisTemplate<String, String> redisTemplate;

	@Override
	public Booking addBookingInformation(Booking booking) {

		SavingInformation savingInformation = bookingPossibilityChecker.getSavingInformationForBooking(booking);

		if (!savingInformation.unavailableCells().isEmpty()) {
			throw new BookingNotCreatedException("Unavailable for booking cells: " + savingInformation.unavailableCells());
		}

		saveBookingInformationInRedis(savingInformation.cellAndRedisKeyMatch(), booking.getId(),
				booking.getBookingInformation());

		return booking;
	}

	@Override
	public void updateBookingInformation(Date now) {

		for (String key : redisTemplate.keys("*")) {
			for (String value : Objects.requireNonNull(redisTemplate.opsForZSet().range(key, 1, -1))) {
				String[] splitValue =  value.split(";");
				if (splitValue.length != 3) {
					throw new IllegalArgumentException("Invalid z-set value: " + value);
				}

				if (Long.parseLong(splitValue[0]) > now.getTime()) { break; }
				else if (Long.parseLong(splitValue[1]) < now.getTime()) {
					redisTemplate.opsForZSet().remove(key, value);
				}
			}
		}
	}

	private void saveBookingInformationInRedis(Map<Cell, String> cellAndRedisKeyMatch, String bookingId,
											   BookingInformation bookingInformation) {
		for (Cell cell : cellAndRedisKeyMatch.keySet()) {
			String value = bookingInformation.getStartBookingDate().getTime() + ";" +
					bookingInformation.getEndBookingDate().getTime() + ";" +
					bookingId;
			redisTemplate.opsForZSet().add(
					cellAndRedisKeyMatch.get(cell),
					value,
					bookingInformation.getStartBookingDate().getTime()
			);
		}
	}
}
