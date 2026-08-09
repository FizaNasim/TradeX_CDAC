package com.backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.backend.dto.IPOApplicationRequestDTO;
import com.backend.dto.IPOApplicationResponseDTO;
import com.backend.entities.IPO;
import com.backend.entities.IPOApplication;
import com.backend.entities.IPOApplicationStatus;
import com.backend.entities.User;
import com.backend.exception.IPOClosedException;
import com.backend.exception.IPONotFoundException;
import com.backend.exception.UserNotFoundException;
import com.backend.repository.IPOApplicationRepository;
import com.backend.repository.IPORepository;
import com.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IPOApplicationServiceImp implements IPOApplicationService {
	private final LoggerService loggerService;
    private final IPOApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final IPORepository ipoRepository;

    private User getLoggedInUser() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "Logged in user not found"));
    }

    @Override
    public IPOApplicationResponseDTO applyIPO(
            IPOApplicationRequestDTO applicationDTO) {

        User user = getLoggedInUser();

        IPO ipo = ipoRepository.findById(applicationDTO.getIpoId())
                .orElseThrow(() ->
                        new IPONotFoundException(
                                "IPO not found with id : "
                                        + applicationDTO.getIpoId()));

        if (!ipo.isOpen()) {
            throw new IPOClosedException(
                    "IPO is closed. Applications are not allowed.");
        }

        if (applicationRepository.existsByUserAndIpo(user, ipo)) {
            throw new RuntimeException(
                    "You have already applied for this IPO.");
        }

        double amount = ipo.getPriceBand() * applicationDTO.getLots();

        if (user.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }

        // Balance Deduct
        user.setBalance(user.getBalance() - amount);
        userRepository.save(user);

        // Save Application
        IPOApplication application = new IPOApplication();

        application.setUser(user);
        application.setIpo(ipo);
        application.setLots(applicationDTO.getLots());
        application.setAmount(amount);
        application.setStatus(IPOApplicationStatus.PENDING);
        application.setAppliedDate(LocalDateTime.now());

        IPOApplication savedApplication =
                applicationRepository.save(application);
        loggerService.log(
        	    "INFO",
        	    "IPO Service",
        	    "User " + user.getId()
        	    + " applied for IPO "
        	    + ipo.getCompanyName()
        	    + " (" + applicationDTO.getLots() + " lots)"
        	);

        return convertToDTO(savedApplication);
    }

    @Override
    public List<IPOApplicationResponseDTO> getAllApplications() {

        return applicationRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<IPOApplicationResponseDTO> getMyApplications(Long userId) {

        User user = getLoggedInUser();

        return applicationRepository.findByUser(user)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public IPOApplicationResponseDTO getApplicationById(Long id) {

        IPOApplication application =
                applicationRepository.findById(id)
                        .orElseThrow(() ->
                                new IPONotFoundException(
                                        "Application not found with id : "
                                                + id));

        return convertToDTO(application);
    }

    @Override
    public void deleteApplication(Long id) {

        IPOApplication application =
                applicationRepository.findById(id)
                        .orElseThrow(() ->
                                new IPONotFoundException(
                                        "Application not found with id : "
                                                + id));

        applicationRepository.delete(application);
    }

    @Override
    public IPOApplicationResponseDTO updateStatus(Long id, String status) {

        IPOApplication application = applicationRepository.findById(id)
                .orElseThrow(() ->
                        new IPONotFoundException("Application Not Found"));

        application.setStatus(
                IPOApplicationStatus.valueOf(status.toUpperCase())
        );

        IPOApplication saved = applicationRepository.save(application);

        return convertToDTO(saved);
    }
    private IPOApplicationResponseDTO convertToDTO(
            IPOApplication application) {

        IPOApplicationResponseDTO dto =
                new IPOApplicationResponseDTO();

        dto.setApplicationId(application.getId());
        dto.setUserId(application.getUser().getId());
        dto.setUserName(application.getUser().getName());
        dto.setIpoId(application.getIpo().getId());
        dto.setCompanyName(application.getIpo().getCompanyName());
        dto.setLots(application.getLots());
        dto.setAmount(application.getAmount());
        dto.setStatus(application.getStatus().name());
        dto.setAppliedDate(application.getAppliedDate());

        return dto;
    }
}