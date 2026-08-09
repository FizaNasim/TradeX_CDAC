package com.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PortfolioRequestDTO {


    @NotNull(message = "User id is required")
    private Long userId;


    @NotNull(message = "Stock id is required")
    private Long stockId;


    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;


    @NotNull(message = "Buy price is required")
    @Positive(message = "Buy price must be greater than zero")
    private Double buyPrice;

}