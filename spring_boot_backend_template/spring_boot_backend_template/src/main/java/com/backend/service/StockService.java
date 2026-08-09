package com.backend.service;

import java.util.List;

import com.backend.dto.StockRequestDTO;
import com.backend.dto.StockResponseDTO;

public interface StockService {

    StockResponseDTO addStock(StockRequestDTO stockDTO);

    List<StockResponseDTO> getAllStocks();

    StockResponseDTO getStockById(Long id);

    StockResponseDTO updateStock(Long id, StockRequestDTO stockDTO);

    void deleteStock(Long id);
    StockResponseDTO updatePrice(Long id, Double price);

}