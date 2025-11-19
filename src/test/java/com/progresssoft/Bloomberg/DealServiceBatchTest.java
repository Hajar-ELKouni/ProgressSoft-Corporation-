package com.progresssoft.Bloomberg;

import com.progresssoft.Bloomberg.dto.DealDto;
import com.progresssoft.Bloomberg.dto.ExceptionDTO;
import com.progresssoft.Bloomberg.model.Deal;
import com.progresssoft.Bloomberg.repository.DealRepository;
import com.progresssoft.Bloomberg.service.DealServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class DealServiceBatchTest {

    private DealRepository repo;
    private DealServiceImpl service;

    @BeforeEach
    void setup() {
        repo = mock(DealRepository.class);
        service = new DealServiceImpl(repo);
    }

    @Test
    void importBatch_partialSuccess() {
        DealDto good = DealDto.builder()
                .dealId("GOOD")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("10")
                .build();

        DealDto bad = DealDto.builder()
                .dealId("") // will fail validation
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("10")
                .build();

        when(repo.existsByDealId("GOOD")).thenReturn(false);
        when(repo.save(any(Deal.class))).thenAnswer(invocation -> invocation.getArgument(0));

        List<Object> results = service.importBatch(List.of(good, bad));

        assertThat(results).hasSize(2);
        assertThat(results.get(0)).isInstanceOf(Deal.class);
        assertThat(results.get(1)).isInstanceOf(ExceptionDTO.class);

        // verify no rollback semantics: repository.save called once only (for GOOD)
        verify(repo, times(1)).save(any(Deal.class));
    }
}
