package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects;

import java.util.regex.Pattern;

/**
 * FlightNumber Value Object.
 *
 * <p>
 * This value object represents the number of the flight paid with a redemption.
 * It throws an IllegalArgumentException if the flight number is null or does not have
 * 2 uppercase letters followed by 3 or 4 digits, such as LA2450.
 * </p>
 *
 * @param flightNumber The flight number, such as LA2450.
 * @author Gustavo Alonso Olivares Lao
 */
public record FlightNumber(String flightNumber) {
    private static final Pattern FLIGHT_NUMBER_PATTERN = Pattern.compile("^[A-Z]{2}\\d{3,4}$");

    /**
     * Compact constructor for FlightNumber.
     * Validates that the flight number is not null and has a valid format.
     * @throws IllegalArgumentException if the flight number is null or has an invalid format.
     */
    public FlightNumber {
        if (flightNumber == null || !FLIGHT_NUMBER_PATTERN.matcher(flightNumber).matches()) {
            throw new IllegalArgumentException("Flight number must have 2 uppercase letters followed by 3 or 4 digits, such as LA2450");
        }
    }
}
