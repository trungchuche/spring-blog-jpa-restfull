package com.codegym.springblogjpa.repository;

import com.codegym.springblogjpa.model.Province;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProvinceRepository extends JpaRepository<Province, Long> {
}
