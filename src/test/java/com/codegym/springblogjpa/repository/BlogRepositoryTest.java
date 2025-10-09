package com.codegym.springblogjpa.repository;

import com.codegym.springblogjpa.model.Blog;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest(classes = com.codegym.springblogjpa.appcongiguration.AppConfiguration.class)
@DataJpaTest
public class BlogRepositoryTest {

    @Autowired
    private IBlogRepository blogRepository;

    @Test
    public void testFindAll() {
        List<Blog> blogs = blogRepository.findAll();
        assertFalse(blogs.isEmpty());
    }
}
