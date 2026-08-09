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


import com.backend.controller.IPOController;
import com.backend.dto.IPORequestDTO;
import com.backend.dto.IPOResponseDTO;
import com.backend.security.JwtFilter;
import com.backend.service.IPOService;


import org.springframework.security.test.context.support.WithMockUser;


import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;


import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@WebMvcTest(IPOController.class)
public class IPOControllerTest {



    @Autowired
    private MockMvc mockMvc;



    @MockBean
    private IPOService ipoService;



    @MockBean
    private JwtFilter jwtFilter;







    // =====================================
    // POST /ipos
    // =====================================

    @Test
    @WithMockUser(username="admin", roles={"ADMIN"})
    void addIPOTest() throws Exception {



        IPOResponseDTO response =
                new IPOResponseDTO();



        when(ipoService.addIPO(any(IPORequestDTO.class)))
                .thenReturn(response);



        mockMvc.perform(
                post("/ipos")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "companyName":"ABC Limited",
                    "price":100,
                    "totalShares":10000
                }
                """)
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // GET /ipos
    // =====================================

    @Test
    @WithMockUser(username="user", roles={"USER"})
    void getAllIPOsTest() throws Exception {



        List<IPOResponseDTO> list =
                Arrays.asList(
                        new IPOResponseDTO()
                );



        when(ipoService.getAllIPOs())
                .thenReturn(list);



        mockMvc.perform(
                get("/ipos")
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // GET /ipos/{id}
    // =====================================

    @Test
    @WithMockUser(username="user", roles={"USER"})
    void getIPOByIdTest() throws Exception {



        when(ipoService.getIPOById(1L))
                .thenReturn(
                        new IPOResponseDTO()
                );



        mockMvc.perform(
                get("/ipos/1")
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // DELETE /ipos/{id}
    // =====================================

    @Test
    @WithMockUser(username="admin", roles={"ADMIN"})
    void deleteIPOTest() throws Exception {



        mockMvc.perform(
                delete("/ipos/1")
                .with(csrf())
        )
        .andExpect(status().isOk());

    }


}