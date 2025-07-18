package com.mccormick.bookingmanagementservice.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class RedisManagementRepository implements ManagementRepository {

	private final RedisTemplate<String, String> redisTemplate;

	@Autowired
	public RedisManagementRepository(RedisTemplate<String, String> redisTemplate) {
		this.redisTemplate = redisTemplate;
	}

	@Override
	public String saveBooking(String redisId, String bookingId) {
		redisTemplate.opsForValue().set(redisId, bookingId);
		return redisId;
	}
}
