package com.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dto.IPORequestDTO;
import com.backend.dto.IPOResponseDTO;
import com.backend.service.IPOService;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
@RestController
@RequestMapping("/ipos")
@RequiredArgsConstructor
public class IPOController {

    private final IPOService ipoService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<IPOResponseDTO> addIPO(
            @Valid @RequestBody IPORequestDTO ipoDTO) {

        IPOResponseDTO savedIPO = ipoService.addIPO(ipoDTO);

        return new ResponseEntity<>(savedIPO, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping
    public ResponseEntity<List<IPOResponseDTO>> getAllIPOs() {

        return ResponseEntity.ok(ipoService.getAllIPOs());
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/{id}")
    public ResponseEntity<IPOResponseDTO> getIPOById(@PathVariable Long id) {

        return ResponseEntity.ok(ipoService.getIPOById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIPO(@PathVariable Long id) {

        ipoService.deleteIPO(id);

        return ResponseEntity.ok("IPO deleted successfully.");
    }
}