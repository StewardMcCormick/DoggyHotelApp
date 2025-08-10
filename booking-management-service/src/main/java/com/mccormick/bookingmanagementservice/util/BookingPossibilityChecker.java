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

	private final RedisTemplate<String, String> redisTemplate;

	private final BookingConstants bookingConstants;

	public SavingInformation getSavingInformationForBooking(Booking booking) {
		BookingInformation bookingInformation = booking.getBookingInformation();
		Map<Cell, String> cellAndRedisKeyMatch = new HashMap<>();
		boolean flag = false;
		List<Cell> unavailableForBookingCells = new LinkedList<>();
		for (Cell cell : bookingInformation.getBookedCells()) {
			Set<String> redisKeys = redisTemplate.keys(getRedisKeysNamePatternByCellType(cell.getCellType()));
			for (String key : redisKeys) {
				flag = isCellPossibleForBooking(key, bookingInformation.getStartBookingDate().getTime(),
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

	private boolean isCellPossibleForBooking(String redisKey, long startBookingDate,
											 long endBookingDate) {

		List<String> redisBookingList = getRedisBookingList(redisKey);
		if (redisBookingList.isEmpty()) { return true; }

		String[] bookingFromRedis;
		if (redisBookingList.size() == 1) {
			bookingFromRedis = redisBookingList.get(0).split(";");
			return (endBookingDate < Long.parseLong(bookingFromRedis[0])) ||
					(startBookingDate > Long.parseLong(bookingFromRedis[1]));
		}
		String[] lastBookingFromRedis = redisBookingList.get(redisBookingList.size() - 1).split(";");
		if (startBookingDate > Long.parseLong(lastBookingFromRedis[1])) {
			return true;
		}

		for (int i = 0; i < redisBookingList.size() - 1; i++) {
			bookingFromRedis = redisBookingList.get(i).split(";");
			if (i == 0 && endBookingDate < Long.parseLong(bookingFromRedis[0])) {
				return true;
			}
			String[] secondBookingFromRedis = redisBookingList.get(i + 1).split(";");

			if (startBookingDate > Long.parseLong(secondBookingFromRedis[0])) { continue; }

			if (startBookingDate < Long.parseLong(bookingFromRedis[1])) { break; }

			if (startBookingDate > Long.parseLong(bookingFromRedis[1]) &&
				endBookingDate < Long.parseLong(secondBookingFromRedis[1])) {
				return true;
			}
		}

		return false;
	}

	private List<String> getRedisBookingList(String redisKey) {
		Set<String> redisBookingSet = redisTemplate.opsForZSet().range(redisKey, 1, -1);
		if (redisBookingSet == null) {
			throw new IllegalArgumentException("Invalid redisKey: " + redisKey + " - redis ZSet is empty");
		}
		return redisBookingSet.stream().toList();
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
