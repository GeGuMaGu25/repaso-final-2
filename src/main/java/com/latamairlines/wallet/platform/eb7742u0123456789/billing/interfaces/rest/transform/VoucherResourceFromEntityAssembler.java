package com.latamairlines.wallet.platform.eb7742u0123456789.billing.interfaces.rest.transform;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.interfaces.rest.resources.VoucherResource;

/**
 * Assembler to convert a Voucher entity to a VoucherResource.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public class VoucherResourceFromEntityAssembler {
    /**
     * Converts a Voucher entity to a VoucherResource.
     *
     * @param entity The {@link Voucher} entity to convert.
     * @return The {@link VoucherResource} resource that results from the conversion.
     */
    public static VoucherResource toResourceFromEntity(Voucher entity) {
        return new VoucherResource(
                entity.getId(),
                entity.getVoucherCode().code(),
                entity.getPassengerDocument(),
                entity.getBalance().amount(),
                entity.getBalance().currency(),
                entity.getActiveRedemptionId(),
                entity.getVoucherStatusName());
    }
}
