package com.progresssoft.Bloomberg;

import com.progresssoft.Bloomberg.dto.DealDto;
import com.progresssoft.Bloomberg.exception.InvalidDealFormatException;
import com.progresssoft.Bloomberg.validator.DealValidator;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class DealValidatorTest {

    private final DealValidator validator = new DealValidator();

    @Test
    void validate_success() {
        DealDto dto = DealDto.builder()
                .dealId("D-1")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("100.50")
                .build();

        // should not throw
        validator.validate(dto);
    }

    @Test
    void validate_missingDealId() {
        DealDto dto = DealDto.builder()
                .dealId("")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("10")
                .build();

        assertThatThrownBy(() -> validator.validate(dto))
                .isInstanceOf(InvalidDealFormatException.class)
                .hasMessageContaining("Deal ID is required");
    }

    @Test
    void validate_invalidCurrencyLength() {
        DealDto dto = DealDto.builder()
                .dealId("D-2")
                .fromCurrency("US")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("10")
                .build();

        assertThatThrownBy(() -> validator.validate(dto))
                .isInstanceOf(InvalidDealFormatException.class)
                .hasMessageContaining("From currency must be a valid 3-letter ISO code");
    }

    @Test
    void validate_invalidTimestamp() {
        DealDto dto = DealDto.builder()
                .dealId("D-3")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("invalid-date")
                .amount("10")
                .build();

        assertThatThrownBy(() -> validator.validate(dto))
                .isInstanceOf(InvalidDealFormatException.class)
                .hasMessageContaining("Invalid deal timestamp format");
    }

    @Test
    void validate_negativeAmount() {
        DealDto dto = DealDto.builder()
                .dealId("D-4")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("-1")
                .build();

        assertThatThrownBy(() -> validator.validate(dto))
                .isInstanceOf(InvalidDealFormatException.class)
                .hasMessageContaining("Amount must be strictly positive");
    }

    @Test
    void validate_invalidAmountFormat() {
        DealDto dto = DealDto.builder()
                .dealId("D-5")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("abc")
                .build();

        assertThatThrownBy(() -> validator.validate(dto))
                .isInstanceOf(InvalidDealFormatException.class)
                .hasMessageContaining("Invalid amount format");
    }
}
