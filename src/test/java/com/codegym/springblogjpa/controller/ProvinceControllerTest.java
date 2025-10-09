package com.codegym.springblogjpa.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.codegym.springblogjpa.service.IProvinceService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.verify;
import org.mockito.Mockito;

import java.util.ArrayList;

@WebMvcTest(ProvinceController.class)
public class ProvinceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IProvinceService provinceService;

    @Test
    public void testProvinceList() throws Exception {
        mockMvc.perform(get("/provinces"))
                .andExpect(status().isOk());
    }

    @Test
    public void testServiceInteraction() {
        // Mock the behavior of the findAll() method
        Mockito.when(provinceService.findAll()).thenReturn(new ArrayList<>());

        // Verify that the findAll() method is never called
        verify(provinceService, Mockito.never()).findAll();
    }
}
