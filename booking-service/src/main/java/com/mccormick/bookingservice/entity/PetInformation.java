package com.mccormick.bookingservice.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PetInformation {

	public enum Species {
		DOG, CAT,
		BIRD, RODENT,
		OTHER;
	}

	public enum PetGender {
		MALE, FEMALE;
	}

	private Species species;

	private String breed;

	private PetGender gender;

	private String passportName;

	private String homeName;

	private Integer age;

	private String nutritionalFeatures;

	private String numberOfWalksPerDay;

	private String allergicInstructions;

	private String contactFeatures;

	private String characterFeatures;

	private String favoriteGames;

	private String dailyRoutine;

	private String additionalCareInformation;
}
