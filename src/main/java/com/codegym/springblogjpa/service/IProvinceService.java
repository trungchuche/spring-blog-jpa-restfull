package com.codegym.springblogjpa.service;

import com.codegym.springblogjpa.model.Province;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IProvinceService extends IGenerateService<Province> {
    Page<Province> findAll(Pageable pageable);

    List<Province> findAll();
}
