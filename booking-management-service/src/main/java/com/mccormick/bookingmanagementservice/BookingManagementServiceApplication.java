package com.mccormick.bookingmanagementservice;

import com.mccormick.bookingmanagementservice.config.BookingConstants;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.TimeZone;

@SpringBootApplication
@RequiredArgsConstructor
public class BookingManagementServiceApplication {

	@Value("${application.timezone:UTC}")
	private String timezone;

	private final RedisTemplate<String, String> redisTemplate;

	private final BookingConstants cellsConfig;

	@Value("${spring.application.name}")
	private String applicationName;

	public static void main(String[] args) {
		SpringApplication.run(BookingManagementServiceApplication.class, args);
	}

	@PostConstruct
	private void setTimeZone() {
		TimeZone.setDefault(TimeZone.getTimeZone(timezone));
	}

	@PostConstruct
	private void setDefaultRedisDbStructr() {
		if (redisTemplate.keys("*").isEmpty()) {
			int numberOfLargeDogCells = cellsConfig.NUMBER_OF_LARGE_DOG_CELLS;
			int numberOfSmallDogCells = cellsConfig.NUMBER_OF_SMALL_DOG_CELLS;
			for (int i = 0; i < numberOfLargeDogCells; i++) {
				redisTemplate.opsForZSet().add("large_dog_cell_" + i, "0", 0);
			}
			for (int i = 0; i < numberOfSmallDogCells; i++) {
				redisTemplate.opsForZSet().add("small_dog_cell_" + i, "0", 0);
			}
		}
	}

	@PostConstruct
	private void setMdcLoggingVariables() {
		MDC.put("application_name", applicationName);
	}
}
