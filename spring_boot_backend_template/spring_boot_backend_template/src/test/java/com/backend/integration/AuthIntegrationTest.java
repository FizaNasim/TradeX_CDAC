package com.backend.integration;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;


import com.backend.entities.User;
import com.backend.entities.UserRole;
import com.backend.repository.UserRepository;


import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.transaction.annotation.Transactional;



@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AuthIntegrationTest {


    @Autowired
    private MockMvc mockMvc;


    @Autowired
    private UserRepository userRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;


    private String testEmail;



    @BeforeEach
    void setup() {


        long time = System.currentTimeMillis();


        testEmail = "test" + time + "@gmail.com";


        User user = new User();


        user.setName("Test User");


        user.setEmail(testEmail);


        user.setPassword(
                passwordEncoder.encode("password")
        );


        user.setMobileNo(
                "99" + (time % 100000000)
        );


        user.setPanNo(
                "ABCDE" + (time % 10000)
        );


        user.setAadharNo(
                "123456789" + (time % 1000)
        );


        user.setBalance(10000);


        user.setRole(UserRole.ROLE_USER);



        userRepository.save(user);

    }





    @Test
    void loginIntegrationTest() throws Exception {


        mockMvc.perform(
                post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "email":"%s",
                    "password":"password"
                }
                """.formatted(testEmail))
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.token").exists());


    }


}