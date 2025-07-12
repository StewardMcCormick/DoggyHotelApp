package com.mccormick.bookingservice.service;

import com.mccormick.bookingservice.entity.Booking;
import com.mccormick.bookingservice.repository.bookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

	private final bookingRepository bookingRepository;

	@Autowired
	public BookingService(bookingRepository bookingRepository) {
		this.bookingRepository = bookingRepository;
	}

	public List<Booking> findAllByTelegramUserChatId(Long telegramUserChatId) {
		return bookingRepository.findAllByTelegramUserChatId(telegramUserChatId);
	}

	public void save(Booking booking) {
		bookingRepository.save(booking);
	}
}
