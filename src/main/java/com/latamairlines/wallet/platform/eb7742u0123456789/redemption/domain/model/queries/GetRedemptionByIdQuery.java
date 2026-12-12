package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.queries;

/**
 * Query to get redemption by id.
 *
 * @param id The ID of the redemption to retrieve. Cannot be null or less than or equal to 0.
 * @author Gustavo Alonso Olivares Lao
 */
public record GetRedemptionByIdQuery(Long id) {
    /**
     * Compact constructor for GetRedemptionByIdQuery.
     * Validates that the id is not null and is greater than 0.
     * @throws IllegalArgumentException if id is null or less than or equal to 0.
     */
    public GetRedemptionByIdQuery {
        if (id == null || id <= 0) throw new IllegalArgumentException("Redemption id is required.");
    }
}
