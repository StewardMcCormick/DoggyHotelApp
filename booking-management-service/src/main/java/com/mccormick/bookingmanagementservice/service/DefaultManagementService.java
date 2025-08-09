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

	private final RedisTemplate<String, String[]> redisTemplate;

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
			for (String[] value : Objects.requireNonNull(redisTemplate.opsForZSet().range(key, 0, -1))) {
				if (value.length != 3) {
					throw new IllegalArgumentException("Invalid z-set value: " + Arrays.toString(value));
				}

				if (Long.parseLong(value[0]) > now.getTime()) { break; }
				else if (Long.parseLong(value[1]) < now.getTime()) {
					redisTemplate.opsForZSet().remove(key, (Object) value);
				}
			}
		}
	}

	private void saveBookingInformationInRedis(Map<Cell, String> cellAndRedisKeyMatch, String bookingId,
											   BookingInformation bookingInformation) {
		for (Cell cell : cellAndRedisKeyMatch.keySet()) {
			redisTemplate.opsForZSet().add(
					cellAndRedisKeyMatch.get(cell),
					new String[] {
							String.valueOf(bookingInformation.getStartBookingDate().getTime()),
							String.valueOf(bookingInformation.getEndBookingDate()),
							bookingId
					},
					bookingInformation.getStartBookingDate().getTime()
			);
		}
	}
}
