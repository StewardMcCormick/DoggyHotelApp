package com.mccormick.bookingservice.entity;

public enum CellType {

	CELL_FOR_BIRD("bird"),
	CELL_FOR_LARGE_DOG("largeDog"),
	CELL_FOR_MEDIUM_AND_SMALL_DOG("mediumAndSmallDog"),
	CELL_FOR_RODENT("rodent");

	CellType(String type) {
	}
}
