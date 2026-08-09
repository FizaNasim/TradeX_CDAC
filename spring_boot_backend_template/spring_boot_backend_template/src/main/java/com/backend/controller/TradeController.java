package com.backend.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dto.TradeRequestDTO;
import com.backend.dto.TradeResponseDTO;
import com.backend.service.TradeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;



@RestController
@RequestMapping("/trades")
@RequiredArgsConstructor
public class TradeController {



    private final TradeService tradeService;




    // ==============================
    // BUY / SELL TRADE
    // POST /trades
    // ==============================

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<TradeResponseDTO> addTrade(
            @Valid @RequestBody TradeRequestDTO tradeDTO) {


        TradeResponseDTO savedTrade =
                tradeService.executeTrade(tradeDTO);


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedTrade);
    }







    // ==============================
    // GET USER TRADES
    // GET /trades/my
    // ==============================

    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<TradeResponseDTO>> getMyTrades() {


        return ResponseEntity.ok(
                tradeService.getMyTrades(null)
        );
    }







    // ==============================
    // GET TRADE BY ID
    // GET /trades/{id}
    // ==============================

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<TradeResponseDTO> getTradeById(
            @PathVariable Long id) {


        return ResponseEntity.ok(
                tradeService.getTradeById(id)
        );
    }

 // ==============================
 // GET ALL TRADES (ADMIN)
 // ==============================

 @GetMapping
 @PreAuthorize("hasRole('ADMIN')")
 public ResponseEntity<List<TradeResponseDTO>> getAllTrades() {

     return ResponseEntity.ok(
             tradeService.getAllTrades()
     );

 }

    // DELETE TRADE
    //DELETE /trades/{id}
    // ==============================

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteTrade(
            @PathVariable Long id) {


        tradeService.deleteTrade(id);


        return ResponseEntity.ok(
                "Trade deleted successfully."
        );
    }


}