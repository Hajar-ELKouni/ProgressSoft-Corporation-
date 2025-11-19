package com.progresssoft.Bloomberg.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DealDto {

    private String dealId;         
    private String fromCurrency;   
    private String toCurrency;     
    private String dealTimestamp; 
    private String amount; 
    
   
}
