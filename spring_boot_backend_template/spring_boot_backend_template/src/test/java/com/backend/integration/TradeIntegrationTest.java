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


import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;


import com.backend.entities.Stock;
import com.backend.entities.User;
import com.backend.entities.UserRole;

import com.backend.repository.StockRepository;
import com.backend.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;



@SpringBootTest
@AutoConfigureMockMvc
public class TradeIntegrationTest {


    @Autowired
    private MockMvc mockMvc;


    @Autowired
    private UserRepository userRepository;


    @Autowired
    private StockRepository stockRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;



    private Long stockId;

    private Long userId;

    private String userEmail;



    @BeforeEach
    void setup(){


        long time = System.currentTimeMillis();



        User user = new User();


        user.setName("Trade User");


        userEmail = "trade" + time + "@gmail.com";

        user.setEmail(userEmail);



        user.setPassword(
                passwordEncoder.encode("password")
        );



        user.setMobileNo(
                "88" + (time % 100000000)
        );



        user.setPanNo(
                "ABCDE" + (time % 10000)
        );



        user.setAadharNo(
                "987654321" + (time % 1000)
        );



        user.setBalance(50000);



        user.setRole(UserRole.ROLE_USER);



        User savedUser =
                userRepository.save(user);



        userId = savedUser.getId();






        Stock stock = new Stock();


        stock.setCompanyName("TCS");


        stock.setSymbol(
                "TCS" + time
        );


        stock.setCurrentPrice(3500.0);



        Stock savedStock =
                stockRepository.save(stock);



        stockId = savedStock.getId();



    }






    @Test
    @WithMockUser(
            username = "dummy",
            roles = {"USER"}
    )
    void buyTradeIntegrationTest() throws Exception {



        // manually set authentication username
        // because service reads SecurityContext email

        mockMvc.perform(
                post("/trades")
                .with(
                    SecurityMockMvcRequestPostProcessors
                    .user(userEmail)
                )
                .with(
                    SecurityMockMvcRequestPostProcessors.csrf()
                )
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "userId": %d,
                    "stockId": %d,
                    "quantity": 2,
                    "price": 3500,
                    "tradeType": "BUY"
                }
                """.formatted(userId, stockId))
        )
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.tradeType")
                .value("BUY"));



    }


}