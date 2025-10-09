package com.codegym.springblogjpa.service;

import com.codegym.springblogjpa.model.Province;
import com.codegym.springblogjpa.repository.IProvinceRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = com.codegym.springblogjpa.appcongiguration.AppConfiguration.class)
public class ProvinceServiceTest {

    @Autowired
    private IProvinceService provinceService;

    @MockBean
    private IProvinceRepository provinceRepository;

    @Test
    public void testFindById() {
        Province province = new Province();
        province.setId(1L);
        Mockito.when(provinceRepository.findById(1L)).thenReturn(Optional.of(province));

        Optional<Province> result = provinceService.findById(1L);
        assertTrue(result.isPresent());
    }
}
