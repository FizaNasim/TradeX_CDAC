package com.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dto.PortfolioRequestDTO;
import com.backend.dto.PortfolioResponseDTO;
import com.backend.dto.PortfolioSummaryDTO;
import com.backend.service.PortfolioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/portfolio")
@RequiredArgsConstructor
public class PortfolioController {


    private final PortfolioService portfolioService;



    @PreAuthorize("hasRole('USER')")
    @PostMapping
    
    public ResponseEntity<PortfolioResponseDTO> addPortfolio(
            @Valid @RequestBody PortfolioRequestDTO portfolioDTO) {


        PortfolioResponseDTO savedPortfolio =
                portfolioService.addPortfolio(portfolioDTO);


        return new ResponseEntity<>(
                savedPortfolio,
                HttpStatus.CREATED
        );
    }





    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PortfolioResponseDTO>> getMyPortfolio(
            @PathVariable Long userId) {


        return ResponseEntity.ok(
                portfolioService.getMyPortfolio(userId)
        );
    }





    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{id}")
    public ResponseEntity<PortfolioResponseDTO> getPortfolioById(
            @PathVariable Long id) {


        return ResponseEntity.ok(
                portfolioService.getPortfolioById(id)
        );
    }



 //   @PreAuthorize("hasRole('USER')")

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePortfolio(
            @PathVariable Long id) {


        portfolioService.deletePortfolio(id);


        return ResponseEntity.ok(
                "Portfolio deleted successfully."
        );
    }
    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<PortfolioResponseDTO>> getMyPortfolio(){

        return ResponseEntity.ok(
            portfolioService.getMyPortfolio(null)
        );
        
    }
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/summary")
    public ResponseEntity<PortfolioSummaryDTO> getPortfolioSummary() {

        return ResponseEntity.ok(
                portfolioService.getPortfolioSummary()
        );
    }

}