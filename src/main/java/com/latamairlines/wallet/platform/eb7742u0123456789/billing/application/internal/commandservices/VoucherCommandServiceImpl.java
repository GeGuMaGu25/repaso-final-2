package com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.internal.commandservices;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.commandservices.VoucherCommandService;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.commands.ApplyRedemptionToVoucherCommand;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.commands.SeedVouchersCommand;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.valueobjects.VoucherCode;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.repositories.VoucherRepository;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.ApplicationError;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.Result;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Application service that executes voucher commands.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Service
public class VoucherCommandServiceImpl implements VoucherCommandService {
    private final VoucherRepository voucherRepository;

    public VoucherCommandServiceImpl(VoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @Override
    public void handle(SeedVouchersCommand command) {
        if (!voucherRepository.isEmpty()) return;
        List.of(
                new Voucher(new VoucherCode("LTM-100001"), "45892310", new Money(new BigDecimal("450.00"), "USD")),
                new Voucher(new VoucherCode("LTM-100002"), "71204988", new Money(new BigDecimal("1200.50"), "USD")),
                new Voucher(new VoucherCode("LTM-100003"), "09481722", new Money(new BigDecimal("0.00"), "PEN")),
                new Voucher(new VoucherCode("LTM-100004"), "41029384", new Money(new BigDecimal("850.00"), "PEN"))
        ).forEach(voucherRepository::save);
    }

    @Override
    public Result<Long, ApplicationError> handle(ApplyRedemptionToVoucherCommand command) {
        if (voucherRepository.existsByActiveRedemptionId(command.redemptionId()))
            return Result.success(command.voucherId());
        var voucher = voucherRepository.findById(command.voucherId());
        if (voucher.isEmpty())
            return Result.failure(ApplicationError.notFound("Voucher", command.voucherId().toString()));
        var voucherToUpdate = voucher.get();
        try {
            voucherToUpdate.applyRedemption(command.redemptionId(), command.redeemedAmount());
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.businessRuleViolation("apply-redemption", e.getMessage()));
        }
        var updatedVoucher = voucherRepository.save(voucherToUpdate);
        return Result.success(updatedVoucher.getId());
    }
}
