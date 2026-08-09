package com.backend.integration;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


import org.junit.jupiter.api.Test;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;


import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;


import org.springframework.security.test.context.support.WithMockUser;

import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;



@SpringBootTest
@AutoConfigureMockMvc
public class StockIntegrationTest {



    @Autowired
    private MockMvc mockMvc;





    // ===============================
    // ADD STOCK INTEGRATION TEST
    // ===============================

    @Test
    @WithMockUser(
            username = "admin@gmail.com",
            roles = {"ADMIN"}
    )
    void addStockIntegrationTest() throws Exception {


        long time = System.currentTimeMillis();


        mockMvc.perform(
                post("/stocks")
                .with(
                    SecurityMockMvcRequestPostProcessors.csrf()
                )
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "companyName":"TCS",
                    "symbol":"TCS_%d",
                    "currentPrice":3500
                }
                """.formatted(time))
        )
        .andExpect(status().isCreated());


    }







    // ===============================
    // GET ALL STOCKS INTEGRATION TEST
    // ===============================


    @Test
    @WithMockUser(
            username = "user@gmail.com",
            roles = {"USER"}
    )
    void getAllStocksIntegrationTest() throws Exception {


        mockMvc.perform(
                get("/stocks")
        )
        .andExpect(status().isOk());


    }


}