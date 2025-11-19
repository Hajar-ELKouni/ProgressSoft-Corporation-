package com.progresssoft.Bloomberg.validator;

import com.progresssoft.Bloomberg.dto.DealDto;
import com.progresssoft.Bloomberg.exception.InvalidDealFormatException;

import java.math.BigDecimal;
import java.time.Instant;

public class DealValidator {

    public void validate(DealDto request) {

        validateDealId(request.getDealId());
        validateCurrency("From currency", request.getFromCurrency());
        validateCurrency("To currency", request.getToCurrency());
        validateTimestamp(request.getDealTimestamp());
        validateAmount(request.getAmount());
    }

    // -------------------------------------
    // VALIDATIONS
    // -------------------------------------
    private void validateDealId(String dealId) {
        if (dealId == null || dealId.isBlank()) {
            throw new InvalidDealFormatException("Deal ID is required");
        }
    }

    private void validateCurrency(String field, String currency) {
        if (currency == null || currency.isBlank()) {
            throw new InvalidDealFormatException(field + " is required");
        }

        currency = currency.trim();

        if (currency.length() != 3) {
            throw new InvalidDealFormatException(field + " must be a valid 3-letter ISO code");
        }

        if (!currency.matches("^[A-Za-z]{3}$")) {
            throw new InvalidDealFormatException(field + " must contain only letters");
        }
    }

    private void validateTimestamp(String timestamp) {
        if (timestamp == null || timestamp.isBlank()) {
            throw new InvalidDealFormatException("Deal timestamp is required");
        }

        try {
            Instant.parse(timestamp);
        } catch (Exception e) {
            throw new InvalidDealFormatException("Invalid deal timestamp format. Expected ISO-8601 (ex: 2024-11-13T15:30:00Z)");
        }
    }

    private void validateAmount(String amountStr) {
        if (amountStr == null || amountStr.isBlank()) {
            throw new InvalidDealFormatException("Amount is required");
        }

        try {
            BigDecimal amount = new BigDecimal(amountStr.trim());

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new InvalidDealFormatException("Amount must be strictly positive");
            }

        } catch (NumberFormatException e) {
            throw new InvalidDealFormatException("Invalid amount format. Must be a valid number");
        }
    }
}
