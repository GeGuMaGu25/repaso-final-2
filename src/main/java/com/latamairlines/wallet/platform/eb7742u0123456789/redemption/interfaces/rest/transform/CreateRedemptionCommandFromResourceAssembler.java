package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.transform;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.commands.CreateRedemptionCommand;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.FlightNumber;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.VoucherId;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.resources.CreateRedemptionResource;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Assembler to convert a CreateRedemptionResource to a CreateRedemptionCommand.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public class CreateRedemptionCommandFromResourceAssembler {
    /**
     * Date and time format of the requestedAt value in the request.
     */
    public static final DateTimeFormatter REQUESTED_AT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Converts a CreateRedemptionResource to a CreateRedemptionCommand.
     *
     * @param resource The {@link CreateRedemptionResource} resource to convert.
     * @return The {@link CreateRedemptionCommand} command that results from the conversion.
     * @throws IllegalArgumentException if any value object is not valid or requestedAt has an invalid format.
     */
    public static CreateRedemptionCommand toCommandFromResource(CreateRedemptionResource resource) {
        return new CreateRedemptionCommand(
                new VoucherId(resource.voucherId()),
                new FlightNumber(resource.flightNumber()),
                new Money(resource.redeemedAmount(), resource.redeemedCurrency()),
                toLocalDateTime(resource.requestedAt()));
    }

    /**
     * Converts a requestedAt string with the format yyyy-MM-dd HH:mm:ss to a LocalDateTime.
     *
     * @param requestedAt The requestedAt string.
     * @return The {@link LocalDateTime} value.
     * @throws IllegalArgumentException if requestedAt does not have the format yyyy-MM-dd HH:mm:ss.
     */
    private static LocalDateTime toLocalDateTime(String requestedAt) {
        try {
            return LocalDateTime.parse(requestedAt, REQUESTED_AT_FORMATTER);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("requestedAt must have the format yyyy-MM-dd HH:mm:ss", exception);
        }
    }
}
