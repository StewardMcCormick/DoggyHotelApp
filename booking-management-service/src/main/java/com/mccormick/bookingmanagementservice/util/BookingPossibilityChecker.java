package com.mccormick.bookingmanagementservice.util;

import com.mccormick.bookingmanagementservice.config.BookingConstants;
import com.mccormick.bookingmanagementservice.model.Booking;
import com.mccormick.bookingmanagementservice.model.BookingInformation;
import com.mccormick.bookingmanagementservice.model.Cell;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@RequiredArgsConstructor
public class BookingPossibilityChecker {

	private final RedisTemplate<String, String[]> redisTemplate;

	private final BookingConstants bookingConstants;

	public SavingInformation getSavingInformationForBooking(Booking booking) {
		BookingInformation bookingInformation = booking.getBookingInformation();
		Map<Cell, String> cellAndRedisKeyMatch = new HashMap<>();
		boolean flag = false;
		List<Cell> unavailableForBookingCells = new LinkedList<>();
		for (Cell cell : bookingInformation.getBookedCells()) {
			Set<String> redisKeys = redisTemplate.keys(getRedisKeysNamePatternByCellType(cell.getCellType()));
			for (String key : redisKeys) {
				flag = isCellPossibleForBooking(cell, key, bookingInformation.getStartBookingDate().getTime(),
						bookingInformation.getEndBookingDate().getTime());
				if (flag) {
					cellAndRedisKeyMatch.put(cell, key);
					break;
				}
			}
			if (!flag) {
				unavailableForBookingCells.add(cell);
			}
		}

		return new SavingInformation(cellAndRedisKeyMatch, unavailableForBookingCells);
	}

	private boolean isCellPossibleForBooking(Cell cell, String redisKey, long startBookingDate,
											 long endBookingDate) {
		Set<String[]> redisBookingSet = redisTemplate.opsForZSet().range(redisKey, 0, -1);
		if (redisBookingSet == null) {
			throw new IllegalArgumentException("Invalid redisKey: " + redisKey + " - redis ZSet is empty");
		} else if (redisBookingSet.isEmpty()) { return true; }

		boolean flag = true;
		for (String[] bookingFromRedis : redisBookingSet) { // bookingFromRedis - [startBookingDate, endBookingDate, id]
			if ((Long.parseLong(bookingFromRedis[0]) <= endBookingDate && endBookingDate <= Long.parseLong(bookingFromRedis[1])) ||
					(Long.parseLong(bookingFromRedis[0]) <= startBookingDate && startBookingDate <= Long.parseLong(bookingFromRedis[1])) ||
					(Long.parseLong(bookingFromRedis[0]) > startBookingDate && Long.parseLong(bookingFromRedis[1]) < endBookingDate)) {
				flag = false;
			} else {
				flag = true;
			}

			if (Long.parseLong(bookingFromRedis[0]) > endBookingDate) {
				return flag;
			}
		}
		return flag;
	}

	private String getRedisKeysNamePatternByCellType(Cell.CellType type) {
		switch (type) {
			case CELL_FOR_LARGE_DOG -> {
				return bookingConstants.LARGE_DOG_CELL_NAME_PATTERN;
			}
			case CELL_FOR_MEDIUM_AND_SMALL_DOG -> {
				return bookingConstants.SMALL_DOG_CELL_NAME_PATTERN;
			}
			default -> throw new IllegalArgumentException("Invalid cell type: " + type);
		}
	}
}
