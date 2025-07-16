package com.mccormick.bookingservice.service;

import com.mccormick.bookingservice.entity.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingService {

	Booking create(Booking booking);

	List<Booking> findAllByTelegramUserChatId(Long telegramUserChatId);

	Optional<Booking> findById(String id);

	void deleteById(String id);
}
