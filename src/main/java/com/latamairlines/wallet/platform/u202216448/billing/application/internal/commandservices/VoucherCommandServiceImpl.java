package com.latamairlines.wallet.platform.u202216448.billing.application.internal.commandservices;

import com.latamairlines.wallet.platform.u202216448.billing.application.commandservices.VoucherCommandService;
import com.latamairlines.wallet.platform.u202216448.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.u202216448.billing.domain.model.commands.SeedVouchersCommand;
import com.latamairlines.wallet.platform.u202216448.billing.domain.model.valueobjects.VoucherCode;
import com.latamairlines.wallet.platform.u202216448.billing.domain.repositories.VoucherRepository;
import com.latamairlines.wallet.platform.u202216448.shared.domain.model.valueobjects.Money;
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
}
