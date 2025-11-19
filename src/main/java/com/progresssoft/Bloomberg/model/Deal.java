package com.progresssoft.Bloomberg.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "deal")
public class Deal {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
	
	@Column(name = "deal_id", unique = true, nullable = false)
	private String dealId;

    @Column(name = "from_currency_iso_code", nullable = false)
    private String fromCurrency;
    
    @Column(name = "to_currency_iso_code", nullable = false)
    private String toCurrency;

    @Column(name = "amount", nullable = false)
	private BigDecimal amount;
    
    @Column(name = "deal_timestamp", nullable = false)
    private Instant dealTimestamp;
}
