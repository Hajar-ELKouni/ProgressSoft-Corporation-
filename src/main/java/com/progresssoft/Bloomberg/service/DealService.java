package com.progresssoft.Bloomberg.service;

import java.util.List;

import com.progresssoft.Bloomberg.dto.DealDto;
import com.progresssoft.Bloomberg.model.Deal;

public interface DealService {

	Deal importDeal(DealDto dto);
	List<Object> importBatch (List<DealDto> deals);
	void saveDeal(Deal deal);
}
