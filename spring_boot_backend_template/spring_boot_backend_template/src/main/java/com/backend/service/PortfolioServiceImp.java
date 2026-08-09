
package com.backend.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.backend.dto.PortfolioRequestDTO;
import com.backend.dto.PortfolioResponseDTO;
import com.backend.dto.PortfolioSummaryDTO;
import com.backend.entities.Portfolio;
import com.backend.entities.Stock;
import com.backend.entities.User;
import com.backend.exception.PortfolioNotFoundException;
import com.backend.exception.StockNotFoundException;
import com.backend.exception.UserNotFoundException;
import com.backend.repository.PortfolioRepository;
import com.backend.repository.StockRepository;
import com.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PortfolioServiceImp implements PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final UserRepository userRepository;
    private final StockRepository stockRepository;


    // =========================================================
    // GET LOGGED-IN USER
    // =========================================================

    private User getLoggedInUser() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "Logged in user not found"
                        )
                );
    }


    // =========================================================
    // ADD PORTFOLIO
    // =========================================================

    @Override
    public PortfolioResponseDTO addPortfolio(
            PortfolioRequestDTO portfolioDTO) {

        User user = getLoggedInUser();

        Stock stock = stockRepository
                .findById(portfolioDTO.getStockId())
                .orElseThrow(() ->
                        new StockNotFoundException(
                                "Stock not found with id : "
                                        + portfolioDTO.getStockId()
                        ));


        Portfolio portfolio;

        Optional<Portfolio> existingPortfolio =
                portfolioRepository
                        .findByUserAndStock(user, stock);


        if (existingPortfolio.isPresent()) {

            portfolio = existingPortfolio.get();

            portfolio.setQuantity(
                    portfolio.getQuantity()
                            + portfolioDTO.getQuantity()
            );

        } else {

            portfolio = new Portfolio();

            portfolio.setUser(user);

            portfolio.setStock(stock);

            portfolio.setQuantity(
                    portfolioDTO.getQuantity()
            );

            portfolio.setBuyPrice(
                    portfolioDTO.getBuyPrice()
            );
        }


        Portfolio saved =
                portfolioRepository.save(portfolio);

        return convertToDTO(saved);
    }


    // =========================================================
    // GET MY PORTFOLIO
    // =========================================================

    @Override
    public List<PortfolioResponseDTO> getMyPortfolio(
            Long userId) {

        User user = getLoggedInUser();

        return portfolioRepository
                .findByUser(user)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    // =========================================================
    // GET PORTFOLIO BY ID
    // =========================================================

    @Override
    public PortfolioResponseDTO getPortfolioById(
            Long id) {

        Portfolio portfolio =
                portfolioRepository.findById(id)
                        .orElseThrow(() ->
                                new PortfolioNotFoundException(
                                        "Portfolio not found with id : "
                                                + id
                                )
                        );

        return convertToDTO(portfolio);
    }


    // =========================================================
    // DELETE PORTFOLIO
    // =========================================================

    @Override
    public void deletePortfolio(Long id) {

        Portfolio portfolio =
                portfolioRepository.findById(id)
                        .orElseThrow(() ->
                                new PortfolioNotFoundException(
                                        "Portfolio not found with id : "
                                                + id
                                )
                        );

        portfolioRepository.delete(portfolio);
    }


    // =========================================================
    // PORTFOLIO SUMMARY
    // =========================================================

    @Override
    public PortfolioSummaryDTO getPortfolioSummary() {

        User user = getLoggedInUser();

        List<Portfolio> portfolios =
                portfolioRepository.findByUser(user);


        double totalInvestment = 0;

        double portfolioValue = 0;


        for (Portfolio p : portfolios) {

            // Money invested when buying
            double investment =
                    p.getBuyPrice()
                            * p.getQuantity();

            totalInvestment += investment;


            // Current market value
            double currentValue =
                    p.getStock().getCurrentPrice()
                            * p.getQuantity();

            portfolioValue += currentValue;
        }


        // Profit / Loss
        double profitLoss =
                portfolioValue - totalInvestment;


        PortfolioSummaryDTO dto =
                new PortfolioSummaryDTO();


        // Available cash balance
        dto.setCurrentBalance(
                user.getBalance()
        );


        dto.setTotalInvestment(
                totalInvestment
        );


        dto.setPortfolioValue(
                portfolioValue
        );


        dto.setProfitLoss(
                profitLoss
        );


        return dto;
    }


    // =========================================================
    // ENTITY → DTO
    // =========================================================

    private PortfolioResponseDTO convertToDTO(
            Portfolio portfolio) {

        PortfolioResponseDTO dto =
                new PortfolioResponseDTO();


        dto.setPortfolioId(
                portfolio.getId()
        );


        dto.setUserId(
                portfolio.getUser().getId()
        );


        dto.setUserName(
                portfolio.getUser().getName()
        );


        dto.setStockId(
                portfolio.getStock().getId()
        );


        dto.setCompanyName(
                portfolio.getStock().getCompanyName()
        );


        dto.setSymbol(
                portfolio.getStock().getSymbol()
        );


        dto.setQuantity(
                portfolio.getQuantity()
        );


        dto.setBuyPrice(
                portfolio.getBuyPrice()
        );


        // =====================================================
        // CURRENT MARKET PRICE
        // =====================================================

        Double currentPrice =
                portfolio.getStock().getCurrentPrice();

        dto.setCurrentPrice(
                currentPrice
        );


        // =====================================================
        // PROFIT / LOSS
        // =====================================================

        Double investment =
                portfolio.getBuyPrice()
                        * portfolio.getQuantity();

        Double currentValue =
                currentPrice
                        * portfolio.getQuantity();


        Double profitLoss =
                currentValue - investment;


        dto.setProfitLoss(
                profitLoss
        );


        return dto;
    }
}

