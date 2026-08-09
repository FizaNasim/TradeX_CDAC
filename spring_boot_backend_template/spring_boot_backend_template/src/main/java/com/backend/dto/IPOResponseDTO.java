package com.backend.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IPOResponseDTO {

    private Long ipoId;

    private String companyName;

    private Double priceBand;

    private LocalDate openDate;

    private LocalDate closeDate;

    // NEW
    private boolean open;
    private long daysLeft;
}