package com.mccormick.bookingservice.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PetInformation {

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
