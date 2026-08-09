package com.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockResponseDTO {

    private Long stockId;

    private String companyName;

    private String symbol;

    private Double currentPrice;

}