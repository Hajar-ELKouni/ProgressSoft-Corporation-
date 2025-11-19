package com.progresssoft.Bloomberg.service;

import com.progresssoft.Bloomberg.dto.DealDto;
import com.progresssoft.Bloomberg.dto.ExceptionDTO;
import com.progresssoft.Bloomberg.exception.DealAlreadyExistsException;
import com.progresssoft.Bloomberg.model.Deal;
import com.progresssoft.Bloomberg.repository.DealRepository;
import com.progresssoft.Bloomberg.validator.DealValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DealServiceImpl implements DealService {

    private final DealRepository dealRepository;
    private final DealValidator validator = new DealValidator();

    @Override
    public Deal importDeal(DealDto dto) {

        // 1️- Validation
        validator.validate(dto);
        log.debug("Validation passed for dealId={}", dto.getDealId());

        // 2️ - Déduplication
        if (dealRepository.existsByDealId(dto.getDealId())) {
            log.warn("Duplicate deal rejected: {}", dto.getDealId());
            throw new DealAlreadyExistsException("Deal ID already exists: " + dto.getDealId());
        }

        // 3️ - Mapping DTO → Entity
        Deal deal = new Deal();
        deal.setDealId(dto.getDealId());
        deal.setFromCurrency(dto.getFromCurrency());
        deal.setToCurrency(dto.getToCurrency());
        deal.setDealTimestamp(Instant.parse(dto.getDealTimestamp()));
        deal.setAmount(new BigDecimal(dto.getAmount()));

        // 4️- Save
        Deal saved = dealRepository.save(deal);

        // 🟢 Log essentiel : succès
        log.info("Deal imported successfully: {}", saved.getDealId());

        return saved;
    }
    
    
    public List<Object> importBatch(List<DealDto> deals) {

        List<Object> results = new ArrayList<>();

        for (DealDto dto : deals) {
            try {
                Deal saved = importDeal(dto);   // appelle ton import deal unitaire
                results.add(saved);
            } catch (Exception e) {
                // No rollback: on continue même si 1 deal échoue
                results.add(
                    ExceptionDTO.builder()
                            .error("DEAL-ERROR")
                            .message(e.getMessage())
                            .details("Deal failed for ID: " + dto.getDealId())
                            .build()
                );
            }
        }

        return results;
    }


	@Override
	public void saveDeal(Deal deal) {
         dealRepository.save(deal);		
	}


}
