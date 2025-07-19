package com.mccormick.bookingmanagementservice.config;

import com.mccormick.bookingmanagementservice.service.ManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.Date;

@EnableScheduling
@Configuration
@RequiredArgsConstructor
public class SchedulerConfig {

	private final ManagementService managementService;

	@Scheduled(cron = "${application.scheduler.bookings-list-update-interval}")
	public void checkBookingsToRemove() {
		managementService.updateBookingInformation(new Date());
	}
}
