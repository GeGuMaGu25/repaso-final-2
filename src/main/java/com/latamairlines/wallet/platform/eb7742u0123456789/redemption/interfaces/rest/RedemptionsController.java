package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.application.commandservices.RedemptionCommandService;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.application.queryservices.RedemptionQueryService;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates.Redemption;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.queries.GetRedemptionByIdQuery;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.resources.CreateRedemptionResource;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.resources.RedemptionResource;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.transform.CreateRedemptionCommandFromResourceAssembler;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.transform.RedemptionResourceFromEntityAssembler;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.ApplicationError;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.Result;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller that exposes redemption resources.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@RestController
@RequestMapping(value = "/api/v1/redemptions", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Redemptions", description = "Voucher redemption management endpoints")
public class RedemptionsController {
    private final RedemptionCommandService redemptionCommandService;
    private final RedemptionQueryService redemptionQueryService;

    /**
     * Constructor
     *
     * @param redemptionCommandService The {@link RedemptionCommandService} instance
     * @param redemptionQueryService   The {@link RedemptionQueryService} instance
     */
    public RedemptionsController(RedemptionCommandService redemptionCommandService, RedemptionQueryService redemptionQueryService) {
        this.redemptionCommandService = redemptionCommandService;
        this.redemptionQueryService = redemptionQueryService;
    }

    /**
     * Create a new redemption
     *
     * @param resource The {@link CreateRedemptionResource} instance
     * @return The {@link RedemptionResource} resource for the created redemption
     */
    @PostMapping
    @Operation(summary = "Create a new redemption", description = "Registers the redemption of a voucher with the PENDING status. The voucher must exist and be eligible for redemption, the currency must match the voucher balance currency and the amount cannot exceed the voucher balance.")
    @ApiResponses(value = {
            @ApiResponse(
                responseCode = "201",
                description = "Redemption created successfully",
                content = @Content(schema = @Schema(implementation = RedemptionResource.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "Voucher not found"),
            @ApiResponse(responseCode = "422", description = "Business rule violation - The voucher is not eligible, the currency does not match or the amount exceeds the voucher balance")
    })
    public ResponseEntity<?> createRedemption(@Valid @RequestBody CreateRedemptionResource resource) {
        var createRedemptionCommand = CreateRedemptionCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = redemptionCommandService.handle(createRedemptionCommand)
                .flatMap(id -> redemptionQueryService.handle(new GetRedemptionByIdQuery(id))
                        .<Result<Redemption, ApplicationError>>map(Result::success)
                        .orElseGet(() -> Result.failure(ApplicationError.notFound("Redemption", id.toString()))));

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                RedemptionResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
