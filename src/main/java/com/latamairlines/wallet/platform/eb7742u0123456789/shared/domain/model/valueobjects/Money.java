package com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.regex.Pattern;

/**
 * Money Value Object.
 *
 * <p>
 * This value object is a common type that can be used by this or other bounded contexts
 * to represent an amount of money in a given currency, such as the balance of a voucher
 * or the amount requested in a redemption.
 * It throws an IllegalArgumentException if the amount is null or negative,
 * or if the currency is not an ISO-4217 code of 3 uppercase letters.
 * </p>
 *
 * @param amount The amount. Cannot be null and must be greater than or equal to 0.00.
 * @param currency The ISO-4217 currency code of 3 uppercase letters, such as USD or PEN.
 * @author Gustavo Alonso Olivares Lao
 */
public record Money(BigDecimal amount, String currency) {
    private static final Pattern CURRENCY_PATTERN = Pattern.compile("^[A-Z]{3}$");

    /**
     * Compact constructor for Money.
     * Validates that the amount is not null or negative and that the currency is a valid ISO-4217 code.
     * @throws IllegalArgumentException if the amount is null or negative, or if the currency is not valid.
     */
    public Money {
        if (amount == null) {
            throw new IllegalArgumentException("Money amount cannot be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Money amount must be greater than or equal to 0.00");
        }
        if (currency == null || !CURRENCY_PATTERN.matcher(currency).matches()) {
            throw new IllegalArgumentException("Money currency must be an ISO-4217 code of 3 uppercase letters, such as USD or PEN");
        }
    }

    /**
     * Checks whether the amount is greater than zero.
     * @return true if the amount is greater than 0.00, false otherwise.
     */
    public boolean isGreaterThanZero() {
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * Checks whether this money has the same currency as another money.
     * @param other The other money.
     * @return true if both currencies are exactly the same, false otherwise.
     */
    public boolean hasSameCurrencyAs(Money other) {
        return other != null && currency.equals(other.currency());
    }

    /**
     * Checks whether this amount is greater than the amount of another money of the same currency.
     * @param other The other money.
     * @return true if this amount is greater than the other amount, false otherwise.
     */
    public boolean isGreaterThan(Money other) {
        return amount.compareTo(other.amount()) > 0;
    }

    /**
     * Subtracts another money from this money. This money is not modified.
     * @param other The money to subtract. It must have the same currency and an amount not greater than this amount.
     * @return A new {@link Money} with the resulting amount and the same currency.
     * @throws IllegalArgumentException if the other money is null, has a different currency or exceeds this amount.
     */
    public Money subtract(Money other) {
        if (!hasSameCurrencyAs(other)) {
            throw new IllegalArgumentException("Money currencies must be the same to subtract");
        }
        if (other.isGreaterThan(this)) {
            throw new IllegalArgumentException("Money amount to subtract cannot exceed the available amount");
        }
        return new Money(amount.subtract(other.amount()), currency);
    }
}
