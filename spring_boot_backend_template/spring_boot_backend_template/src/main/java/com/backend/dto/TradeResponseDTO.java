package com.backend.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TradeResponseDTO {

    private Long tradeId;

    private Long userId;

    private String userName;

    private Long stockId;

    private String companyName;

    private String symbol;

    private String tradeType;

    private Integer quantity;

    private Double price;

    private LocalDateTime tradeDate;

}