
package com.backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.backend.dto.TradeRequestDTO;
import com.backend.dto.TradeResponseDTO;
import com.backend.entities.Portfolio;
import com.backend.entities.Stock;
import com.backend.entities.Trade;
import com.backend.entities.TradeType;
import com.backend.entities.User;
import com.backend.exception.InsufficientBalanceException;
import com.backend.exception.InsufficientStockException;
import com.backend.exception.StockNotFoundException;
import com.backend.exception.TradeNotFoundException;
import com.backend.exception.UserNotFoundException;
import com.backend.repository.PortfolioRepository;
import com.backend.repository.StockRepository;
import com.backend.repository.TradeRepository;
import com.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TradeServiceImp implements TradeService {

    private final PortfolioRepository portfolioRepository;
    private final TradeRepository tradeRepository;
    private final UserRepository userRepository;
    private final StockRepository stockRepository;
    private final LoggerService loggerService;


    // =========================================================
    // GET LOGGED-IN USER USING JWT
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
    // BUY / SELL TRADE
    // =========================================================

    @Override
    public TradeResponseDTO executeTrade(
            TradeRequestDTO tradeDTO) {

        // Get logged-in user from JWT
        User user = getLoggedInUser();


        // Find stock
        Stock stock =
                stockRepository.findById(tradeDTO.getStockId())
                        .orElseThrow(() ->
                                new StockNotFoundException(
                                        "Stock not found with id : "
                                                + tradeDTO.getStockId()
                                ));


        // BUY or SELL
        TradeType tradeType =
                TradeType.valueOf(
                        tradeDTO.getTradeType().toUpperCase()
                );


        // =====================================================
        // QUANTITY AND PRICE
        // =====================================================

        Integer quantity =
                tradeDTO.getQuantity();

        Double tradePrice =
                tradeDTO.getPrice();


        // Total amount
        Double totalAmount =
                quantity * tradePrice;


        // Find portfolio
        Portfolio portfolio =
                portfolioRepository
                        .findByUserAndStock(user, stock)
                        .orElse(null);


        // =====================================================
        // BUY STOCK
        // =====================================================

        if (tradeType == TradeType.BUY) {


            // Check balance
            if (user.getBalance() < totalAmount) {

                throw new InsufficientBalanceException(
                        "Insufficient Balance"
                );
            }


            // -------------------------------------------------
            // Deduct money from user balance
            // -------------------------------------------------

            user.setBalance(
                    user.getBalance()
                            - totalAmount
            );

            userRepository.save(user);


            // -------------------------------------------------
            // NEW PORTFOLIO
            // -------------------------------------------------

            if (portfolio == null) {

                portfolio = new Portfolio();

                portfolio.setUser(user);

                portfolio.setStock(stock);

                portfolio.setQuantity(quantity);

                portfolio.setBuyPrice(tradePrice);
            }


            // -------------------------------------------------
            // EXISTING PORTFOLIO
            // -------------------------------------------------

            else {

                Integer oldQuantity =
                        portfolio.getQuantity();

                Double oldBuyPrice =
                        portfolio.getBuyPrice();


                Integer newQuantity =
                        oldQuantity + quantity;


                // Calculate average buy price
                Double averageBuyPrice =
                        (
                                (oldQuantity * oldBuyPrice)
                                        +
                                (quantity * tradePrice)
                        )
                        / newQuantity;


                portfolio.setQuantity(
                        newQuantity
                );

                portfolio.setBuyPrice(
                        averageBuyPrice
                );
            }


            // Save portfolio
            portfolioRepository.save(portfolio);


            // Log BUY
            loggerService.log(
                    "INFO",
                    "Trade Service",
                    "User " + user.getId()
                            + " BUY "
                            + quantity
                            + " shares of "
                            + stock.getCompanyName()
                            + " at price "
                            + tradePrice
            );
        }


        // =====================================================
        // SELL STOCK
        // =====================================================

        else {


            // Portfolio doesn't exist
            if (portfolio == null) {

                throw new InsufficientStockException(
                        "You do not own this stock"
                );
            }


            // Check quantity
            if (portfolio.getQuantity() < quantity) {

                throw new InsufficientStockException(
                        "Not enough stocks to sell"
                );
            }


            // -------------------------------------------------
            // SELL AMOUNT
            // -------------------------------------------------

            Double sellAmount =
                    quantity * tradePrice;


            // -------------------------------------------------
            // ADD MONEY TO USER BALANCE
            // -------------------------------------------------

            user.setBalance(
                    user.getBalance()
                            + sellAmount
            );

            userRepository.save(user);


            // -------------------------------------------------
            // UPDATE PORTFOLIO
            // -------------------------------------------------

            Integer remainingQuantity =
                    portfolio.getQuantity()
                            - quantity;


            // If user sold all shares
            if (remainingQuantity == 0) {

                portfolioRepository.delete(
                        portfolio
                );
            }


            // If some shares are still remaining
            else {

                portfolio.setQuantity(
                        remainingQuantity
                );

                portfolioRepository.save(
                        portfolio
                );
            }


            // Log SELL
            loggerService.log(
                    "INFO",
                    "Trade Service",
                    "User " + user.getId()
                            + " SELL "
                            + quantity
                            + " shares of "
                            + stock.getCompanyName()
                            + " at price "
                            + tradePrice
                            + " | Amount credited = "
                            + sellAmount
            );
        }


        // =====================================================
        // SAVE TRADE HISTORY
        // =====================================================

        Trade trade =
                new Trade();

        trade.setUser(user);

        trade.setStock(stock);

        trade.setTradeType(tradeType);

        trade.setQuantity(quantity);

        trade.setPrice(tradePrice);

        trade.setTradeDate(
                LocalDateTime.now()
        );


        Trade savedTrade =
                tradeRepository.save(trade);


        return convertToDTO(
                savedTrade
        );
    }


    // =========================================================
    // GET MY TRADES
    // =========================================================

    @Override
    public List<TradeResponseDTO> getMyTrades(
            Long userId) {

        User user =
                getLoggedInUser();

        return tradeRepository
                .findByUser(user)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    // =========================================================
    // GET TRADE BY ID
    // =========================================================

    @Override
    public TradeResponseDTO getTradeById(
            Long id) {

        Trade trade =
                tradeRepository.findById(id)
                        .orElseThrow(() ->
                                new TradeNotFoundException(
                                        "Trade not found with id : "
                                                + id
                                )
                        );

        return convertToDTO(
                trade
        );
    }


    // =========================================================
    // DELETE TRADE
    // =========================================================

    @Override
    public void deleteTrade(
            Long id) {

        Trade trade =
                tradeRepository.findById(id)
                        .orElseThrow(() ->
                                new TradeNotFoundException(
                                        "Trade not found with id : "
                                                + id
                                )
                        );

        tradeRepository.delete(
                trade
        );
    }


    // =========================================================
    // ADMIN - GET ALL TRADES
    // =========================================================

    @Override
    public List<TradeResponseDTO> getAllTrades() {

        return tradeRepository
                .findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }


    // =========================================================
    // ENTITY → DTO
    // =========================================================

    private TradeResponseDTO convertToDTO(
            Trade trade) {

        TradeResponseDTO dto =
                new TradeResponseDTO();


        dto.setTradeId(
                trade.getId()
        );


        dto.setUserId(
                trade.getUser().getId()
        );


        dto.setUserName(
                trade.getUser().getName()
        );


        dto.setStockId(
                trade.getStock().getId()
        );


        dto.setCompanyName(
                trade.getStock().getCompanyName()
        );


        dto.setSymbol(
                trade.getStock().getSymbol()
        );


        dto.setTradeType(
                trade.getTradeType().name()
        );


        dto.setQuantity(
                trade.getQuantity()
        );


        dto.setPrice(
                trade.getPrice()
        );


        dto.setTradeDate(
                trade.getTradeDate()
        );


        return dto;
    }
}

