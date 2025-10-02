package com.codegym.springblogjpa.service.impl;

import com.codegym.springblogjpa.model.Province;
import com.codegym.springblogjpa.repository.IBlogRepository;
import com.codegym.springblogjpa.repository.IProvinceRepository;
import com.codegym.springblogjpa.service.IProvinceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProvinceService implements IProvinceService {
    @Autowired
    private IProvinceRepository IProvinceRepository;



    @Override
    public List<Province> findAll() {
        return IProvinceRepository.findAll();
    }

    @Override
    public void save(Province province) {
        IProvinceRepository.save(province);
    }

    @Override
    public Optional<Province> findById(Long id) {
        return IProvinceRepository.findById(id);
    }

    @Override
    public void remove(Long id) {
        IProvinceRepository.deleteById(id);
    }

    @Override
    public Page<Province> findAll(Pageable pageable) {
        return IProvinceRepository.findAll(pageable);
    }
}
