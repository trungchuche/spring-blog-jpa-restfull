package com.codegym.springblogjpa.repository;

import com.codegym.springblogjpa.model.Blog;
import com.codegym.springblogjpa.model.Province;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBlogRepository extends JpaRepository<Blog, Long> {
    Iterable<Blog> findAllByProvince(Province province);

    Page<Blog> findAll(Pageable pageable);

    Page<Blog> findAllByTitleContaining(Pageable pageable, String title);

    Page<Blog> findAllByAuthorContaining(Pageable pageable, String author);
}
