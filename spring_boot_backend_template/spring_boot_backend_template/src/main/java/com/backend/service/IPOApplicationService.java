package com.backend.service;

import java.util.List;

import com.backend.dto.IPOApplicationRequestDTO;
import com.backend.dto.IPOApplicationResponseDTO;

public interface IPOApplicationService {

    IPOApplicationResponseDTO applyIPO(IPOApplicationRequestDTO applicationDTO);

    List<IPOApplicationResponseDTO> getAllApplications();

    List<IPOApplicationResponseDTO> getMyApplications(Long userId);

    IPOApplicationResponseDTO getApplicationById(Long id);

    void deleteApplication(Long id);

    // ADD THIS
    IPOApplicationResponseDTO updateStatus(Long id, String status);

}