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


import com.backend.controller.PortfolioController;
import com.backend.dto.PortfolioRequestDTO;
import com.backend.dto.PortfolioResponseDTO;
import com.backend.security.JwtFilter;
import com.backend.service.PortfolioService;


import org.springframework.security.test.context.support.WithMockUser;


import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@WebMvcTest(PortfolioController.class)
public class PortfolioControllerTest {



    @Autowired
    private MockMvc mockMvc;



    @MockBean
    private PortfolioService portfolioService;



    @MockBean
    private JwtFilter jwtFilter;





    // =====================================
    // POST /portfolio
    // =====================================

    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    void addPortfolioTest() throws Exception {



        PortfolioResponseDTO response =
                new PortfolioResponseDTO();



        when(portfolioService.addPortfolio(any(PortfolioRequestDTO.class)))
                .thenReturn(response);



        mockMvc.perform(
                post("/portfolio")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "userId":1,
                    "stockId":1,
                    "quantity":10
                }
                """)
        )
        .andExpect(status().isOk());



    }







    // =====================================
    // GET /portfolio/user/{userId}
    // =====================================

    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    void getMyPortfolioTest() throws Exception {



        List<PortfolioResponseDTO> list =
                Arrays.asList(
                        new PortfolioResponseDTO()
                );



        when(portfolioService.getMyPortfolio(1L))
                .thenReturn(list);



        mockMvc.perform(
                get("/portfolio/user/1")
        )
        .andExpect(status().isOk());



    }







    // =====================================
    // GET /portfolio/{id}
    // =====================================

    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    void getPortfolioByIdTest() throws Exception {



        when(portfolioService.getPortfolioById(1L))
                .thenReturn(
                        new PortfolioResponseDTO()
                );



        mockMvc.perform(
                get("/portfolio/1")
        )
        .andExpect(status().isOk());



    }







    // =====================================
    // DELETE /portfolio/{id}
    // =====================================

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void deletePortfolioTest() throws Exception {



        mockMvc.perform(
                delete("/portfolio/1")
                .with(csrf())
        )
        .andExpect(status().isOk());



    }


}