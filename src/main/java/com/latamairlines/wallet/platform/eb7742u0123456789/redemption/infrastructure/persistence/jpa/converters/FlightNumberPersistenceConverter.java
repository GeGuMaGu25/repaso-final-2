package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.converters;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.FlightNumber;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts flight numbers between the domain model and persistence column values.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Converter(autoApply = false)
public class FlightNumberPersistenceConverter implements AttributeConverter<FlightNumber, String> {

    @Override
    public String convertToDatabaseColumn(FlightNumber attribute) {
        return attribute == null ? null : attribute.flightNumber();
    }

    @Override
    public FlightNumber convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new FlightNumber(dbData);
    }
}
