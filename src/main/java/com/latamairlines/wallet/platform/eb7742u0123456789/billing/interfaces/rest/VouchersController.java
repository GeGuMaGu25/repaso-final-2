package com.latamairlines.wallet.platform.eb7742u0123456789.billing.interfaces.rest;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.queryservices.VoucherQueryService;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.queries.GetAllVouchersQuery;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.interfaces.rest.resources.VoucherResource;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.interfaces.rest.transform.VoucherResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller that exposes voucher resources.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@RestController
@RequestMapping(value = "/api/v1/vouchers", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Vouchers", description = "Travel voucher query endpoints")
public class VouchersController {
    private final VoucherQueryService voucherQueryService;

    /**
     * Constructor
     *
     * @param voucherQueryService The {@link VoucherQueryService} instance
     */
    public VouchersController(VoucherQueryService voucherQueryService) {
        this.voucherQueryService = voucherQueryService;
    }

    /**
     * Get all vouchers
     *
     * @return A list of {@link VoucherResource} resources for all vouchers, including the calculated voucher status
     */
    @GetMapping
    @Operation(
        summary = "Get all vouchers",
        description = "Retrieves all the vouchers currently stored, including the calculated voucher status."
    )
    @ApiResponses(value = {
            @ApiResponse(
                responseCode = "200",
                description = "Vouchers found",
                content = @Content(array = @ArraySchema(schema = @Schema(implementation = VoucherResource.class)))
            )
    })
    public ResponseEntity<List<VoucherResource>> getAllVouchers() {
        var vouchers = voucherQueryService.handle(new GetAllVouchersQuery());
        if (vouchers.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        var voucherResources = vouchers.stream()
                .map(VoucherResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(voucherResources);
    }
}
