package com.progresssoft.Bloomberg.controller;

import com.progresssoft.Bloomberg.dto.DealDto;
import com.progresssoft.Bloomberg.model.Deal;
import com.progresssoft.Bloomberg.service.DealService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deals")
@RequiredArgsConstructor
@Slf4j
public class DealController {

    private final DealService dealService;

    @PostMapping("/import")
    public ResponseEntity<Deal> importDeal(@RequestBody DealDto dealDto) {

        // Log simple et nécessaire
        log.info("Received deal import request for {}", dealDto.getDealId());

        Deal saved = dealService.importDeal(dealDto);

        return ResponseEntity.ok(saved);
    }
    
    @PostMapping("/import-batch")
    public ResponseEntity<?> importBatch(@RequestBody List<DealDto> deals) {

        List<Object> results = dealService.importBatch(deals);

        return ResponseEntity.ok(results);
    }

    
    
}
