package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.converters;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.VoucherId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts voucher IDs between the domain model and persistence column values.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Converter(autoApply = false)
public class VoucherIdPersistenceConverter implements AttributeConverter<VoucherId, Long> {

    @Override
    public Long convertToDatabaseColumn(VoucherId attribute) {
        return attribute == null ? null : attribute.voucherId();
    }

    @Override
    public VoucherId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new VoucherId(dbData);
    }
}
