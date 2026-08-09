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


import com.backend.controller.IPOApplicationController;
import com.backend.dto.IPOApplicationRequestDTO;
import com.backend.dto.IPOApplicationResponseDTO;
import com.backend.security.JwtFilter;
import com.backend.service.IPOApplicationService;


import org.springframework.security.test.context.support.WithMockUser;


import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;


import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@WebMvcTest(IPOApplicationController.class)
public class IPOApplicationControllerTest {



    @Autowired
    private MockMvc mockMvc;



    @MockBean
    private IPOApplicationService applicationService;



    @MockBean
    private JwtFilter jwtFilter;







    // =====================================
    // POST /ipo-applications
    // =====================================

    @Test
    @WithMockUser(username="user", roles={"USER"})
    void applyIPOTest() throws Exception {



        IPOApplicationResponseDTO response =
                new IPOApplicationResponseDTO();



        when(applicationService.applyIPO(any(IPOApplicationRequestDTO.class)))
                .thenReturn(response);



        mockMvc.perform(
                post("/ipo-applications")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "ipoId":1,
                    "userId":1,
                    "quantity":10
                }
                """)
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // GET /ipo-applications (ADMIN)
    // =====================================

    @Test
    @WithMockUser(username="admin", roles={"ADMIN"})
    void getAllApplicationsTest() throws Exception {



        List<IPOApplicationResponseDTO> list =
                Arrays.asList(
                        new IPOApplicationResponseDTO()
                );



        when(applicationService.getAllApplications())
                .thenReturn(list);



        mockMvc.perform(
                get("/ipo-applications")
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // GET /ipo-applications/user/{userId}
    // =====================================

    @Test
    @WithMockUser(username="user", roles={"USER"})
    void getMyApplicationsTest() throws Exception {



        List<IPOApplicationResponseDTO> list =
                Arrays.asList(
                        new IPOApplicationResponseDTO()
                );



        when(applicationService.getMyApplications(1L))
                .thenReturn(list);



        mockMvc.perform(
                get("/ipo-applications/user/1")
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // GET /ipo-applications/{id}
    // =====================================

    @Test
    @WithMockUser(username="user", roles={"USER"})
    void getApplicationByIdTest() throws Exception {



        when(applicationService.getApplicationById(1L))
                .thenReturn(
                        new IPOApplicationResponseDTO()
                );



        mockMvc.perform(
                get("/ipo-applications/1")
        )
        .andExpect(status().isOk());

    }







    // =====================================
    // DELETE /ipo-applications/{id}
    // =====================================

    @Test
    @WithMockUser(username="admin", roles={"ADMIN"})
    void deleteApplicationTest() throws Exception {



        mockMvc.perform(
                delete("/ipo-applications/1")
                .with(csrf())
        )
        .andExpect(status().isOk());

    }


}