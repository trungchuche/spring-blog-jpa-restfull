package com.codegym.springblogjpa.service;

import com.codegym.springblogjpa.model.Blog;
import com.codegym.springblogjpa.repository.IBlogRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = com.codegym.springblogjpa.appcongiguration.AppConfiguration.class)
public class BlogServiceTest {

    @Autowired
    private IBlogService blogService;

    @MockBean
    private IBlogRepository blogRepository;

    @Test
    public void testFindById() {
        Blog blog = new Blog();
        blog.setId(1L);
        Mockito.when(blogRepository.findById(1L)).thenReturn(Optional.of(blog));

        Optional<Blog> result = blogService.findById(1L);
        assertTrue(result.isPresent());
    }
}
