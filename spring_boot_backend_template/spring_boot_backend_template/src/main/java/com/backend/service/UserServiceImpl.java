package com.backend.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.backend.dto.UserRegistrationRequestDTO;
import com.backend.dto.UserResponseDTO;
import com.backend.entities.User;
import com.backend.entities.UserRole;
import com.backend.exception.DuplicateResourceException;
import com.backend.exception.UserNotFoundException;

import com.backend.repository.UserRepository;
import com.backend.repository.TradeRepository;
import com.backend.repository.PortfolioRepository;
import com.backend.repository.IPOApplicationRepository;



import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {



    private final UserRepository userRepository;
    private final LoggerService loggerService;

    private final PasswordEncoder passwordEncoder;


    private final TradeRepository tradeRepository;

    private final PortfolioRepository portfolioRepository;

    private final IPOApplicationRepository ipoApplicationRepository;





    @Override
    public UserResponseDTO registerUser(
            UserRegistrationRequestDTO userDTO) {



        if (userRepository.existsByEmail(userDTO.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already registered"
            );

        }



        if (userRepository.existsByMobileNo(userDTO.getMobileNo())) {

            throw new DuplicateResourceException(
                    "Mobile number already registered"
            );

        }



        if (userRepository.existsByPanNo(userDTO.getPanNo())) {

            throw new DuplicateResourceException(
                    "PAN number already registered"
            );

        }



        if (userRepository.existsByAadharNo(userDTO.getAadharNo())) {

            throw new DuplicateResourceException(
                    "Aadhaar number already registered"
            );

        }




        User user = new User();


        user.setName(userDTO.getName());

        user.setEmail(userDTO.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        userDTO.getPassword()
                )
        );


        user.setMobileNo(userDTO.getMobileNo());

        user.setPanNo(userDTO.getPanNo());

        user.setAadharNo(userDTO.getAadharNo());


        user.setBalance(20000.0);

        user.setRole(UserRole.ROLE_USER);



        User savedUser =
                userRepository.save(user);
        loggerService.log(
        	    "INFO",
        	    "User Service",
        	    "New user registered : " + savedUser.getEmail()
        	);



        return convertToDTO(savedUser);

    }







    @Override
    public List<UserResponseDTO> getAllUsers() {


        return userRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());

    }







    @Override
    public UserResponseDTO getUserById(Long id) {


        User user =
                userRepository.findById(id)
                .orElseThrow(() ->

                    new UserNotFoundException(
                        "User not found with id : " + id
                    )

                );


        return convertToDTO(user);

    }








    @Override
    public UserResponseDTO getProfile() {


        Authentication authentication =
                SecurityContextHolder
                .getContext()
                .getAuthentication();



        String email =
                authentication.getName();



        User user =
                userRepository.findByEmail(email)
                .orElseThrow(() ->

                    new UserNotFoundException(
                        "Logged in user not found"
                    )

                );



        return convertToDTO(user);

    }








    @Override
    public void deleteUser(Long id) {


        User user =
                userRepository.findById(id)
                .orElseThrow(() ->

                    new UserNotFoundException(
                        "User not found with id : " + id
                    )

                );



        // delete child tables first

        tradeRepository.deleteByUser(user);


        portfolioRepository.deleteByUser(user);


        ipoApplicationRepository.deleteByUser(user);



        // delete user

        userRepository.delete(user);


    }








    private UserResponseDTO convertToDTO(User user) {


        UserResponseDTO dto =
                new UserResponseDTO();



        dto.setId(user.getId());

        dto.setName(user.getName());

        dto.setEmail(user.getEmail());

        dto.setMobileNo(user.getMobileNo());

        dto.setPanNo(user.getPanNo());

        dto.setBalance(user.getBalance());

        dto.setRole(
                user.getRole().name()
        );



        return dto;


    }



}