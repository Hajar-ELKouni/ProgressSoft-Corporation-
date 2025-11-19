package com.progresssoft.Bloomberg.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.progresssoft.Bloomberg.model.Deal;

public interface DealRepository extends JpaRepository<Deal, Long> {
	  
     boolean existsByDealId(String dealId);


     Optional<Deal> findByDealId(String dealId);

}
