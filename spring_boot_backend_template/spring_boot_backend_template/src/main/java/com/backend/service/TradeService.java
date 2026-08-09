package com.backend.service;

import java.util.List;

import com.backend.dto.TradeRequestDTO;
import com.backend.dto.TradeResponseDTO;

public interface TradeService {

    TradeResponseDTO executeTrade(TradeRequestDTO tradeRequestDTO);

    List<TradeResponseDTO> getMyTrades(Long userId);

    // NEW
    List<TradeResponseDTO> getAllTrades();

    TradeResponseDTO getTradeById(Long id);

    void deleteTrade(Long id);

}