package com.latamairlines.wallet.platform.u202216448.billing.infrastructure.persistence.jpa.converters;

import com.latamairlines.wallet.platform.u202216448.billing.domain.model.valueobjects.VoucherCode;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts voucher codes between the domain model and persistence column values.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Converter(autoApply = false)
public class VoucherCodePersistenceConverter implements AttributeConverter<VoucherCode, String> {

    @Override
    public String convertToDatabaseColumn(VoucherCode attribute) {
        return attribute == null ? null : attribute.code();
    }

    @Override
    public VoucherCode convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new VoucherCode(dbData);
    }
}
