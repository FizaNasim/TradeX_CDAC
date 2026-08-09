package com.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockRequestDTO {


    @NotBlank(message = "Company name is required")
    private String companyName;


    @NotBlank(message = "Symbol is required")
    private String symbol;


    @NotNull(message = "Current price is required")
    @Positive(message = "Current price must be greater than zero")
    private Double currentPrice;

}