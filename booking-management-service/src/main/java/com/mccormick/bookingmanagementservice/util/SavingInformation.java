package com.mccormick.bookingmanagementservice.util;

import com.mccormick.bookingmanagementservice.model.Cell;

import java.util.List;
import java.util.Map;

public record SavingInformation(Map<Cell, String> cellAndRedisKeyMatch, List<Cell> unavailableCells) {

}
