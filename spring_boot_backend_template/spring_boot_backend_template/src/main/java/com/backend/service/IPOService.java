package com.backend.service;

import java.util.List;

import com.backend.dto.IPORequestDTO;
import com.backend.dto.IPOResponseDTO;

public interface IPOService {

    IPOResponseDTO addIPO(IPORequestDTO ipoDTO);

    List<IPOResponseDTO> getAllIPOs();

    IPOResponseDTO getIPOById(Long id);

    void deleteIPO(Long id);

}