package com.backend.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.backend.dto.IPORequestDTO;
import com.backend.dto.IPOResponseDTO;
import com.backend.entities.IPO;
import com.backend.exception.IPONotFoundException;
import com.backend.repository.IPORepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IPOServiceImp implements IPOService {

    private final IPORepository ipoRepository;

    @Override
    public IPOResponseDTO addIPO(IPORequestDTO ipoDTO) {

        IPO ipo = new IPO();

        ipo.setCompanyName(ipoDTO.getCompanyName());
        ipo.setPriceBand(ipoDTO.getPriceBand());
        ipo.setOpenDate(ipoDTO.getOpenDate());
        ipo.setCloseDate(ipoDTO.getCloseDate());

        IPO savedIPO = ipoRepository.save(ipo);

        return convertToDTO(savedIPO);
    }

    @Override
    public List<IPOResponseDTO> getAllIPOs() {

        return ipoRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public IPOResponseDTO getIPOById(Long id) {

        IPO ipo = ipoRepository.findById(id)
                .orElseThrow(() ->
                        new IPONotFoundException(
                                "IPO not found with id : " + id));

        return convertToDTO(ipo);
    }

    @Override
    public void deleteIPO(Long id) {

        IPO ipo = ipoRepository.findById(id)
                .orElseThrow(() ->
                        new IPONotFoundException(
                                "IPO not found with id : " + id));

        ipoRepository.delete(ipo);
    }

    private IPOResponseDTO convertToDTO(IPO ipo) {

        IPOResponseDTO dto = new IPOResponseDTO();

        dto.setIpoId(ipo.getId());
        dto.setCompanyName(ipo.getCompanyName());
        dto.setPriceBand(ipo.getPriceBand());
        dto.setOpenDate(ipo.getOpenDate());
        dto.setCloseDate(ipo.getCloseDate());

        // IPO Open / Closed
        dto.setOpen(ipo.isOpen());

        // Days Left
        long daysLeft = ChronoUnit.DAYS.between(
                LocalDate.now(),
                ipo.getCloseDate());

        dto.setDaysLeft(daysLeft < 0 ? 0 : daysLeft);

        return dto;
    }
}