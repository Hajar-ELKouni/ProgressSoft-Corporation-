package com.progresssoft.Bloomberg;

import com.progresssoft.Bloomberg.dto.DealDto;
import com.progresssoft.Bloomberg.exception.DealAlreadyExistsException;
import com.progresssoft.Bloomberg.model.Deal;
import com.progresssoft.Bloomberg.repository.DealRepository;
import com.progresssoft.Bloomberg.service.DealServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

class DealServiceImplTest {

    private DealRepository repo;
    private DealServiceImpl service;

    @BeforeEach
    void setup() {
        repo = mock(DealRepository.class);
        service = new DealServiceImpl(repo); // validator instantiated inside
    }

    @Test
    void importDeal_success() {
        DealDto dto = DealDto.builder()
                .dealId("D-100")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("123.45")
                .build();

        when(repo.existsByDealId("D-100")).thenReturn(false);

        ArgumentCaptor<Deal> captor = ArgumentCaptor.forClass(Deal.class);
        when(repo.save(any(Deal.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Deal saved = service.importDeal(dto);

        verify(repo).existsByDealId("D-100");
        verify(repo).save(captor.capture());

        Deal captured = captor.getValue();
        assertThat(captured.getDealId()).isEqualTo("D-100");
        assertThat(captured.getFromCurrency()).isEqualTo("USD");
        assertThat(captured.getToCurrency()).isEqualTo("EUR");
        assertThat(captured.getAmount()).isEqualByComparingTo(new BigDecimal("123.45"));
        assertThat(captured.getDealTimestamp()).isEqualTo(Instant.parse("2024-11-13T15:30:00Z"));

        assertThat(saved.getDealId()).isEqualTo("D-100");
    }

    @Test
    void importDeal_duplicate() {
        DealDto dto = DealDto.builder()
                .dealId("D-101")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("10")
                .build();

        when(repo.existsByDealId("D-101")).thenReturn(true);

        assertThatThrownBy(() -> service.importDeal(dto))
                .isInstanceOf(DealAlreadyExistsException.class)
                .hasMessageContaining("Deal ID already exists");

        verify(repo).existsByDealId("D-101");
        verify(repo, never()).save(any());
    }

    @Test
    void saveDeal_callsRepository() {
        Deal deal = new Deal();
        deal.setDealId("x");
        service.saveDeal(deal);
        verify(repo).save(deal);
    }
}
