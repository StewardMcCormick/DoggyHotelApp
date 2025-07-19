package com.mccormick.bookingmanagementservice.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Cell {

	public enum CellType {
		CELL_FOR_BIRD,
		CELL_FOR_LARGE_DOG,
		CELL_FOR_MEDIUM_AND_SMALL_DOG,
		CELL_FOR_RODENT;
	}

	private CellType cellType;

	private Integer numberOfNeededCell;
}
