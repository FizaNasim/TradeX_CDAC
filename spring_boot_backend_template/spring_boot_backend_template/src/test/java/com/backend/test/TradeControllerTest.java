package com.backend.test;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import com.backend.controller.TradeController;
import com.backend.dto.TradeRequestDTO;
import com.backend.dto.TradeResponseDTO;
import com.backend.security.JwtFilter;
import com.backend.service.TradeService;


import org.springframework.security.test.context.support.WithMockUser;


import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@WebMvcTest(TradeController.class)
public class TradeControllerTest {



    @Autowired
    private MockMvc mockMvc;



    @MockBean
    private TradeService tradeService;



    @MockBean
    private JwtFilter jwtFilter;





    // =====================================
    // POST /trades
    // =====================================

    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    void addTradeTest() throws Exception {



        TradeResponseDTO response =
                new TradeResponseDTO();



        when(tradeService.executeTrade(any(TradeRequestDTO.class)))
                .thenReturn(response);



        mockMvc.perform(
                post("/trades")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "stockId":1,
                    "quantity":10,
                    "tradeType":"BUY"
                }
                """)
        )
       // .andExpect(status().isCreated());
        .andExpect(status().isOk());


    }






    // =====================================
    // GET /trades/my
    // =====================================

    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    void getMyTradesTest() throws Exception {



        List<TradeResponseDTO> trades =
                Arrays.asList(
                        new TradeResponseDTO()
                );



        when(tradeService.getMyTrades(any()))
                .thenReturn(trades);



        mockMvc.perform(
                get("/trades/my")
        )
        .andExpect(status().isOk());



    }







    // =====================================
    // GET /trades/{id}
    // =====================================

    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    void getTradeByIdTest() throws Exception {



        when(tradeService.getTradeById(1L))
                .thenReturn(
                        new TradeResponseDTO()
                );



        mockMvc.perform(
                get("/trades/1")
        )
        .andExpect(status().isOk());



    }







    // =====================================
    // DELETE /trades/{id}
    // =====================================

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void deleteTradeTest() throws Exception {



        mockMvc.perform(
                delete("/trades/1")
                .with(csrf())
        )
        .andExpect(status().isOk());



    }



}