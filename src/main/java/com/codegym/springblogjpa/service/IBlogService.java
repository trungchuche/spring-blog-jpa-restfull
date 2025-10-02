package com.codegym.springblogjpa.service;

import com.codegym.springblogjpa.model.Blog;
import com.codegym.springblogjpa.model.Province;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IBlogService extends IGenerateService<Blog>{
    Iterable<Blog> findAllByProvince(Province province);

    Page<Blog> findAll(Pageable pageable);

//    Page<Blog> findAllByTitleContaining(Pageable pageable, String title);

    Page<Blog> findAllByAuthorContaining(Pageable pageable, String author);

    List<Blog> findAll();
}
