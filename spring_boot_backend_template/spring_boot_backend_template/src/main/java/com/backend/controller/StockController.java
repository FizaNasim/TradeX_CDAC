package com.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.backend.dto.StockRequestDTO;
import com.backend.dto.StockResponseDTO;
import com.backend.service.StockService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;


@RestController
@RequestMapping("/stocks")
@RequiredArgsConstructor
public class StockController {


    private final StockService stockService;



    
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StockResponseDTO addStock(
            @Valid @RequestBody StockRequestDTO stockDTO) {

        return stockService.addStock(stockDTO);
    }
    
    
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping
    public List<StockResponseDTO> getAllStocks() {

        return stockService.getAllStocks();
    }





    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/{id}")
    public StockResponseDTO getStockById(
            @PathVariable Long id) {

        return stockService.getStockById(id);
    }




    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    
    public StockResponseDTO updateStock(
            @PathVariable Long id,
            @Valid @RequestBody StockRequestDTO stockDTO) {

        return stockService.updateStock(id, stockDTO);
    }





    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteStock(
            @PathVariable Long id) {

        stockService.deleteStock(id);

        return "Stock deleted successfully";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/price")
    public StockResponseDTO updatePrice(
            @PathVariable Long id,
            @RequestParam Double price) {

        return stockService.updatePrice(id, price);
    }

}