package com.backend.service;

import com.backend.dto.UserRegistrationRequestDTO;
import com.backend.dto.UserResponseDTO;

import java.util.List;

public interface UserService {

    UserResponseDTO registerUser(UserRegistrationRequestDTO userDTO);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

    UserResponseDTO getProfile();

    void deleteUser(Long id);

}