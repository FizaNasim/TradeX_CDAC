
package com.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PortfolioResponseDTO {

    private Long portfolioId;

    private Long userId;

    private String userName;

    private Long stockId;

    private String companyName;

    private String symbol;

    private Integer quantity;

    private Double buyPrice;

    // Current market price
    private Double currentPrice;

    // Current profit / loss
    private Double profitLoss;
}

