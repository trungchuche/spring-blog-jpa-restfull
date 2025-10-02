package com.codegym.springblogjpa.service.impl;

import com.codegym.springblogjpa.model.Blog;
import com.codegym.springblogjpa.model.Province;
import com.codegym.springblogjpa.repository.IBlogRepository;
import com.codegym.springblogjpa.service.IBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogService implements IBlogService {
    @Autowired
    private IBlogRepository iBlogRepository;


    @Override
    public Iterable<Blog> findAllByProvince(Province province) {
        return iBlogRepository.findAllByProvince(province);
    }

    @Override
    public Page<Blog> findAll(Pageable pageable) {
        return iBlogRepository.findAll(pageable);
    }

//    @Override
//    public Page<Blog> findAllByTitleContaining(Pageable pageable, String title) {
//        return iBlogRepository.findAllByTitleContaining(pageable, title);
//    }

    @Override
    public Page<Blog> findAllByAuthorContaining(Pageable pageable, String author) {
        return iBlogRepository.findAllByAuthorContaining(pageable, author);
    }

    @Override
    public List<Blog> findAll() {
        return iBlogRepository.findAll();
    }

    @Override
    public void save(Blog blog) {
        iBlogRepository.save(blog);
    }

    @Override
    public Optional<Blog> findById(Long id) {
        return iBlogRepository.findById(id);
    }

    @Override
    public void remove(Long id) {
        iBlogRepository.deleteById(id);
    }
}
