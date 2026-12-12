package com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.internal.eventhandlers;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.commandservices.VoucherCommandService;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.commands.SeedVouchersCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * Application lifecycle handler that ensures the initial vouchers are seeded when the application is ready.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Service
@Slf4j
public class ApplicationReadyEventHandler {
    private final VoucherCommandService voucherCommandService;

    public ApplicationReadyEventHandler(VoucherCommandService voucherCommandService) {
        this.voucherCommandService = voucherCommandService;
    }

    /**
     * Handles the Spring application-ready event and triggers voucher seeding verification.
     *
     * @param event Spring Boot readiness event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        log.info("Starting to verify if vouchers seeding is needed for {} at {}", applicationName, currentTimestamp());
        var seedVouchersCommand = new SeedVouchersCommand();
        voucherCommandService.handle(seedVouchersCommand);
        log.info("Vouchers seeding verification finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
