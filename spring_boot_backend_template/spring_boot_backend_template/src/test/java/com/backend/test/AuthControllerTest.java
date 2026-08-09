package com.backend.test;


import static org.mockito.ArgumentMatchers.any;


import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;


import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;


import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import org.springframework.http.MediaType;


import org.springframework.test.web.servlet.MockMvc;

import com.backend.controller.AuthController;
import com.backend.security.JwtUtil;

import com.backend.entities.User;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;

// CSRF token ke liye
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

// Expected HTTP status check karne ke liye
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(AuthController.class)
// Sirf AuthController ka Web layer test kar rahe hain.
// Pura application/database start nahi kar rahe.

@AutoConfigureMockMvc(addFilters = false)
// MockMvc automatically configure hota hai.
// addFilters=false ka matlab security filters ko is test me bypass kar rahe hain.

public class AuthControllerTest {


    @Autowired
    private MockMvc mockMvc;
    // MockMvc fake browser/Postman ki tarah HTTP request bhejega.


    @MockBean
    private AuthenticationManager authenticationManager;
    // Real AuthenticationManager ki jagah fake/mock object.


    @MockBean
    private JwtUtil jwtUtil;
    // Real JwtUtil ki jagah mock object.
    // Test ke time actual JWT generate nahi karna.


    @Test
    void loginTest() throws Exception {
        // Ye login API ka unit/web test hai.


        Authentication authentication =
                org.mockito.Mockito.mock(Authentication.class);
        // Fake Authentication object create kar rahe hain.


        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);
        // Jab controller authenticationManager.authenticate() call karega,
        // fake authentication object return kar do.
        //
        // Real database/password checking yahan nahi ho rahi.


        User user = new User();
        // Fake User object create kar rahe hain.

        user.setEmail("test@gmail.com");
        // Fake user ka email.


        when(jwtUtil.generateToken(any(User.class)))
                .thenReturn("dummy-jwt-token");
        // IMPORTANT:
        //
        // Actual JwtUtil ka method:
        // generateToken(User user)
        //
        // Isliye String nahi, User.class pass karna hai.
        //
        // Jab bhi generateToken(User) call ho,
        // "dummy-jwt-token" return kar do.


        mockMvc.perform(
                post("/auth/login")
                // POST /auth/login request bhej rahe hain.

                .with(csrf())
                // CSRF token add kar rahe hain.

                .contentType(MediaType.APPLICATION_JSON)
                // Request ka data JSON format me hai.

                .content("""
                {
                    "email":"test@gmail.com",
                    "password":"password"
                }
                """)
                // Login request body.
        )

        .andExpect(status().isOk());
        // Expect kar rahe hain ki response HTTP 200 OK ho.


    }

}