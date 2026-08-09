package com.backend.service;

import java.util.List;

import com.backend.dto.PortfolioRequestDTO;
import com.backend.dto.PortfolioResponseDTO;
import com.backend.dto.PortfolioSummaryDTO;

public interface PortfolioService {

    PortfolioResponseDTO addPortfolio(PortfolioRequestDTO portfolioDTO);

    List<PortfolioResponseDTO> getMyPortfolio(Long userId);

    PortfolioResponseDTO getPortfolioById(Long id);

    void deletePortfolio(Long id);
    PortfolioSummaryDTO getPortfolioSummary();

}