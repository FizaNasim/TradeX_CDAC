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


import com.backend.controller.StockController;
import com.backend.dto.StockRequestDTO;
import com.backend.dto.StockResponseDTO;
import com.backend.security.JwtFilter;
import com.backend.service.StockService;


import org.springframework.security.test.context.support.WithMockUser;


import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@WebMvcTest(StockController.class)
public class StockControllerTest {



    @Autowired
    private MockMvc mockMvc;



    @MockBean
    private StockService stockService;



    @MockBean
    private JwtFilter jwtFilter;





    // =====================================
    // POST /stocks
    // =====================================

    @Test
    @WithMockUser(username="admin", roles={"ADMIN"})
    void addStockTest() throws Exception {



        StockResponseDTO response =
                new StockResponseDTO();



        when(stockService.addStock(any(StockRequestDTO.class)))
                .thenReturn(response);



        mockMvc.perform(
                post("/stocks")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "name":"TCS",
                    "symbol":"TCS",
                    "price":3500
                }
                """)
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // GET /stocks
    // =====================================

    @Test
    @WithMockUser(username="user", roles={"USER"})
    void getAllStocksTest() throws Exception {



        List<StockResponseDTO> stocks =
                Arrays.asList(
                        new StockResponseDTO()
                );



        when(stockService.getAllStocks())
                .thenReturn(stocks);



        mockMvc.perform(
                get("/stocks")
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // GET /stocks/{id}
    // =====================================

    @Test
    @WithMockUser(username="user", roles={"USER"})
    void getStockByIdTest() throws Exception {



        when(stockService.getStockById(1L))
                .thenReturn(
                        new StockResponseDTO()
                );



        mockMvc.perform(
                get("/stocks/1")
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // PUT /stocks/{id}
    // =====================================

    @Test
    @WithMockUser(username="admin", roles={"ADMIN"})
    void updateStockTest() throws Exception {



        when(stockService.updateStock(
                any(Long.class),
                any(StockRequestDTO.class)))
                .thenReturn(
                        new StockResponseDTO()
                );



        mockMvc.perform(
                put("/stocks/1")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "name":"Infosys",
                    "symbol":"INFY",
                    "price":2000
                }
                """)
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // DELETE /stocks/{id}
    // =====================================

    @Test
    @WithMockUser(username="admin", roles={"ADMIN"})
    void deleteStockTest() throws Exception {



        mockMvc.perform(
                delete("/stocks/1")
                .with(csrf())
        )
        .andExpect(status().isOk());

    }


}