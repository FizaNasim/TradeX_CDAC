package com.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dto.IPOApplicationRequestDTO;
import com.backend.dto.IPOApplicationResponseDTO;
import com.backend.service.IPOApplicationService;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
@RestController
@RequestMapping("/ipo-applications")
@RequiredArgsConstructor
public class IPOApplicationController {

    private final IPOApplicationService applicationService;

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<IPOApplicationResponseDTO> applyIPO(
            @Valid @RequestBody IPOApplicationRequestDTO applicationDTO) {

        IPOApplicationResponseDTO response =
                applicationService.applyIPO(applicationDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<IPOApplicationResponseDTO>> getAllApplications() {

        return ResponseEntity.ok(applicationService.getAllApplications());
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<IPOApplicationResponseDTO>> getMyApplications(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                applicationService.getMyApplications(userId));
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/{id}")
    public ResponseEntity<IPOApplicationResponseDTO> getApplicationById(
            @PathVariable Long id) {

        return ResponseEntity.ok(applicationService.getApplicationById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteApplication(@PathVariable Long id) {

        applicationService.deleteApplication(id);

        return ResponseEntity.ok("IPO Application deleted successfully.");
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/status")
    public ResponseEntity<IPOApplicationResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return ResponseEntity.ok(
                applicationService.updateStatus(id, status)
        );
    }
}