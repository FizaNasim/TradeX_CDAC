package com.backend.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IPOApplicationResponseDTO {

    private Long applicationId;

    private Long userId;

    private String userName;

    private Long ipoId;

    private String companyName;

    private Integer lots;

    private Double amount;

    private String status;

    private LocalDateTime appliedDate;

}