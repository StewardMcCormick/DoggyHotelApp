package com.mccormick.bookingmanagementservice;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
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
			int numberOfLargeDogCells = 11;
			int numberOfSmallDogCells = 26;
			for (int i = 0; i < numberOfLargeDogCells; i++) {
				redisTemplate.opsForList().rightPush("large_dog_cell" + i, "0");
			}
			for (int i = 0; i < numberOfSmallDogCells; i++) {
				redisTemplate.opsForList().rightPush("small_dog_cell" + i, "0");
			}
		}
		System.out.println(redisTemplate.opsForList().rightPop("large_dog_cell1"));
	}
}
