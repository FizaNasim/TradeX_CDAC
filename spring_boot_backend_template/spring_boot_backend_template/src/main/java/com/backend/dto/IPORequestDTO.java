package com.backend.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IPORequestDTO {

    @NotBlank(message = "Company Name is required")
    private String companyName;

    @NotNull(message = "Price Band is required")
    @Positive(message = "Price Band must be greater than 0")
    private Double priceBand;

    @NotNull(message = "Open Date is required")
    @FutureOrPresent(message = "Open Date cannot be in the past")
    private LocalDate openDate;

    @NotNull(message = "Close Date is required")
    private LocalDate closeDate;

}