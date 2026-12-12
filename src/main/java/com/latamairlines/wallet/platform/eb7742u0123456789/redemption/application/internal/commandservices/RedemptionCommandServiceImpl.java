package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.application.internal.commandservices;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.application.commandservices.RedemptionCommandService;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.application.internal.outboundservices.acl.ExternalBillingService;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates.Redemption;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.commands.CreateRedemptionCommand;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.repositories.RedemptionRepository;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.ApplicationError;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.Result;
import org.springframework.stereotype.Service;

/**
 * Application service that executes redemption commands.
 *
 * <p>Before registering a redemption, it validates the existence and eligibility of the voucher,
 * the currency and the available balance through the Billing ACL.</p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Service
public class RedemptionCommandServiceImpl implements RedemptionCommandService {
    private final RedemptionRepository redemptionRepository;
    private final ExternalBillingService externalBillingService;

    public RedemptionCommandServiceImpl(RedemptionRepository redemptionRepository, ExternalBillingService externalBillingService) {
        this.redemptionRepository = redemptionRepository;
        this.externalBillingService = externalBillingService;
    }

    @Override
    public Result<Long, ApplicationError> handle(CreateRedemptionCommand command) {
        var voucherId = command.voucherId();
        if (!externalBillingService.existsVoucher(voucherId))
            return Result.failure(ApplicationError.notFound("Voucher", voucherId.voucherId().toString()));
        if (!externalBillingService.isVoucherEligibleForRedemption(voucherId))
            return Result.failure(ApplicationError.businessRuleViolation("voucher-eligibility",
                    "Voucher %d is not eligible for redemption".formatted(voucherId.voucherId())));
        var balance = externalBillingService.fetchVoucherBalance(voucherId);
        if (balance.isEmpty())
            return Result.failure(ApplicationError.notFound("Voucher", voucherId.voucherId().toString()));
        var redeemedAmount = command.redeemedAmount();
        if (!redeemedAmount.hasSameCurrencyAs(balance.get()))
            return Result.failure(ApplicationError.businessRuleViolation("currency-mismatch",
                    "Redeemed amount currency %s does not match the voucher balance currency %s"
                            .formatted(redeemedAmount.currency(), balance.get().currency())));
        if (redeemedAmount.isGreaterThan(balance.get()))
            return Result.failure(ApplicationError.businessRuleViolation("insufficient-balance",
                    "Redeemed amount %s exceeds the voucher available balance %s"
                            .formatted(redeemedAmount.amount(), balance.get().amount())));
        var redemption = new Redemption(command);
        try {
            redemption = redemptionRepository.save(redemption);
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-redemption", e.getMessage()));
        }
        return Result.success(redemption.getId());
    }
}
