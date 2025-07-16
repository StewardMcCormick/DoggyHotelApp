package com.mccormick.bookingservice.service;

import com.mccormick.bookingservice.entity.Booking;
import com.mccormick.bookingservice.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class DefaultBookingService implements BookingService {

	private final BookingRepository bookingRepository;

	@Autowired
	public DefaultBookingService(BookingRepository bookingRepository) {
		this.bookingRepository = bookingRepository;
	}

	@Override
	public List<Booking> findAllByTelegramUserChatId(Long telegramUserChatId) {
		return this.bookingRepository.findAllByTelegramUserChatId(telegramUserChatId);
	}

	@Override
	public Optional<Booking> findById(String id) {
		return this.bookingRepository.findById(id);
	}

	@Override
	public void deleteById(String id) {
		this.bookingRepository.deleteById(id);
	}

	@Override
	public Booking create(Booking booking) {
		booking.setCreationDate(new Date());
		return this.bookingRepository.save(booking);
	}
}
